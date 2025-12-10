import java.util.Scanner;
public class Calc {
static Scanner input = new Scanner(System.in);

static char GettingTheOpreator() {
char op;
while (true) {
System.out.println("Enter the opreator(-,+,x,/)");
op = input.next().charAt(0);
if (op == '/' || op == 'x' || op == '-' || op == '+' || op == '*') return op;
else System.out.println("Please try again, Availabe options (-,+,x,/)");
}
}

static int TheFirstValue() {
System.out.println("Enter the first value");
return input.nextInt();
}


static int TheSecondValue() {
System.out.println("Enter the second value");
return input.nextInt();
}

static int TheCalculations(int fn, int sn, char op) {
switch (op) {
case'+': return fn + sn;
case'x':
case'*':
return fn * sn;
case'/': return (sn == 0) ? Integer.MIN_VALUE : fn / sn;
case'-': return fn - sn;
}
return Integer.MIN_VALUE;
}
    
static boolean option() {
while(true) {
System.out.println("\nDo you Wish to Do another Calculation?");
System.out.println("enter 1 for Yes");
System.out.println("enter 0 for No");
int res = input.nextInt();
if (res == 1) return true;
else if (res == 0) return false;
else continue;
}
}


public static void main(String[]args){
boolean option;
do {
int fn = TheFirstValue();
char op = GettingTheOpreator();
int sn = TheSecondValue();
int result = TheCalculations(fn,sn,op);
System.out.println("\nResult: " + result);
option = option();
}while(option);
}


}
