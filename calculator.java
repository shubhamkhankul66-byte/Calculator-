import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class calculator {
    int boardWidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String[] buttonValues = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "x",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "=" };

    String[] rightSymbols = { "÷", "x", "-", "+", "=" };
    String[] topSymbols = { "AC", "+/-", "%" };

    JFrame frame = new JFrame("calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonPanel = new JPanel();
    
    String A = "0";
    String operator = null;
    String B = null;

    calculator(){
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);
        
        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonPanel.setLayout(new GridLayout(5, 4));
        buttonPanel.setBackground(customBlack);
        frame.add(buttonPanel);

        for (int i = 0; i < buttonValues.length; i++){
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));
            
            if (Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
            buttonPanel.add(button);
            
            button.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    JButton button = (JButton) e.getSource(); 
                    String buttonValue = button.getText();
                    
                    if (buttonValue.equals("=")) {
                        if (operator != null && A != null){
                            B = displayLabel.getText();
                            double numA = Double.parseDouble(A);
                            double numB = Double.parseDouble(B);
                            if ("+".equals(operator)){
                                displayLabel.setText(removeZeroDecimal(numA + numB));
                            }
                            else if (operator.equals("-")) {
                                displayLabel.setText(removeZeroDecimal(numA - numB));
                            }
                            else if (operator.equals("x")) {
                                displayLabel.setText(removeZeroDecimal(numA * numB));
                            }
                            else if (operator.equals("÷")) {
                                if (numB != 0) {
                                    displayLabel.setText(removeZeroDecimal(numA / numB));
                                } else {
                                    displayLabel.setText("Error");
                                }
                            }
                            operator = null;
                        }
                    }
                    else if ("+-x÷".contains(buttonValue)){
                        if (operator == null ){
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            B = "0";
                        }
                        operator = buttonValue;
                    }
                    else if (Arrays.asList(topSymbols).contains(buttonValue)){
                        if ("AC".equals(buttonValue)){
                            clearAll();
                        }
                        else if (buttonValue.equals("+/-")){
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                        else if (buttonValue.equals("%")){
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                    }
                    else if (buttonValue.equals("√")) {
                        double numDisplay = Double.parseDouble(displayLabel.getText());
                        if (numDisplay >= 0) {
                            displayLabel.setText(removeZeroDecimal(Math.sqrt(numDisplay)));
                        } else {
                            displayLabel.setText("Error");
                        }
                    }
                    else {
                        // Digit or decimal
                        if (buttonValue.equals(".")) {
                            if (!displayLabel.getText().contains(".")) {
                                displayLabel.setText(displayLabel.getText() + ".");
                            }
                        } 
                        else if ("0123456789".contains(buttonValue)) {
                            if (displayLabel.getText().equals("0")) {
                                displayLabel.setText(buttonValue);
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
        }
        frame.setVisible(true);
    }

    public void clearAll() {
        A = "0";
        operator = null;
        B = null;
        displayLabel.setText("0");
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new calculator();
        });
    }
}
