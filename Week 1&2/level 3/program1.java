import java.util.Scanner;

public class program1 {
    public static void main(String[] args) {
        
        try ( 
                Scanner input = new Scanner(System.in)) {
            
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = input.nextDouble();
            
             double celsiusResult = (fahrenheit - 32) * 5.0 / 9.0;
            
            System.out.printf("The %.2f fahrenheit is %.2f celsius.\n", fahrenheit, celsiusResult);
        }
    }
}
