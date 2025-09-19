package com.example.helloandroidlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView textView;
    Button button1, button2, button3, button4, button5, button6, button7, button8, button9, button0;
    Button buttonAdd, buttonSub, buttonMul, buttonDiv;
    Button buttonClear, buttonEquals;

    StringBuilder currentNumber = new StringBuilder();
    double operand1 = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        button1 = findViewById(R.id.Button1); 
        button2 = findViewById(R.id.button7); 
        button3 = findViewById(R.id.button8); 
        buttonAdd = findViewById(R.id.button9); 

        button4 = findViewById(R.id.button10); 
        button5 = findViewById(R.id.button11); 
        button6 = findViewById(R.id.button12); 
        buttonSub = findViewById(R.id.button13); 

        button7 = findViewById(R.id.button14); 
        button8 = findViewById(R.id.button15); 
        button9 = findViewById(R.id.button16); 
        buttonMul = findViewById(R.id.button17); 

        buttonClear = findViewById(R.id.button18); 
        button0 = findViewById(R.id.button19); 
        buttonEquals = findViewById(R.id.button20); 
        buttonDiv = findViewById(R.id.button21); 

        button0.setOnClickListener(this);
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);
        button7.setOnClickListener(this);
        button8.setOnClickListener(this);
        button9.setOnClickListener(this);

        buttonAdd.setOnClickListener(this);
        buttonSub.setOnClickListener(this);
        buttonMul.setOnClickListener(this);
        buttonDiv.setOnClickListener(this);
        buttonClear.setOnClickListener(this);
        buttonEquals.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Button button = (Button) v;
        String buttonText = button.getText().toString();

        if (v.getId() == R.id.button18) { // Changed from R.id.buttonClear to R.id.button18
            currentNumber.setLength(0);
            operand1 = 0;
            operator = "";
            textView.setText("0");
        } else if (v.getId() == R.id.button20) { // Changed from R.id.buttonEquals to R.id.button20
            if (currentNumber.length() > 0 && !operator.isEmpty()) {
                double operand2 = Double.parseDouble(currentNumber.toString());
                double result = 0;
                switch (operator) {
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    case "/":
                        if (operand2 != 0) {
                            result = operand1 / operand2;
                        } else {
                            textView.setText(getString(R.string.calculator_error)); // Changed to use string resource
                            currentNumber.setLength(0);
                            operator = "";
                            operand1 = 0;
                            return;
                        }
                        break;
                }
                textView.setText(String.valueOf(result));
                currentNumber.setLength(0);
                operand1 = result; 
                operator = ""; 
            }
        } else if (buttonText.matches("[0-9]")) { // Number buttons
            if (textView.getText().toString().equals("0") || textView.getText().toString().equals(getString(R.string.calculator_error))) { // Also check against error string resource
                 currentNumber.setLength(0); // Start new number if previous was 0 or Error
            }
            currentNumber.append(buttonText);
            textView.setText(currentNumber.toString());
        } else { // Operator buttons
            if (currentNumber.length() > 0) {
                // If there's an existing operator and a new number, calculate first
                if (!operator.isEmpty()) {
                    //findViewById to get the actual button instance for performClick
                    Button equalsButton = findViewById(R.id.button20);
                    equalsButton.performClick(); 
                }
                operand1 = Double.parseDouble(currentNumber.toString());
                currentNumber.setLength(0);
            }
            // Ensure operand1 is set even if no new number was entered before operator (e.g. 5 * + 3)
            // In this case, use the displayed text if it's a valid number
            else if (textView.getText().length() > 0 && !textView.getText().toString().equals(getString(R.string.calculator_error))) { // Check against error string
                 try {
                    operand1 = Double.parseDouble(textView.getText().toString());
                } catch (NumberFormatException e) {
                    // Error already handled or it's a number
                }
            }
            operator = buttonText;
            // Optionally, display the operator or keep showing operand1
            // textView.setText(operator); // Example: show operator
        }
    }
}
