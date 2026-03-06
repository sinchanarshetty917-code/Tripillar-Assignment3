package ExceptionHandlingandMultireading;

public class ExceptionClass {
    // Custom Exception Class
    class MyException extends Exception {
        MyException(String message) {
            super(message);
        }
    }

    public class Main {
        public static void main(String[] args) {
            try {
                // Throwing custom exception
                throw new MyException("This is a custom exception.");
            }
            catch (MyException e) {
                System.out.println("Exception caught: " + e.getMessage());
            }
        }
    }
}
