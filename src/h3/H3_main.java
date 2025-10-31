package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int i = 1;
		int j = 2;
		int k = -10;
		boolean a = i > j;
		boolean b = i > 200;
		boolean c = j > 100;
		
		if (a==true && b==false && c==false) {
			k = 1;
		}
		if (a == true && b == true && c==false) {
			k=2;
		}
		if (a == true && b == true && c == true) {
			k=3;
		}
		if (a == false && b == false && c == false) {
			k=4;
		}
		
		System.out.println("Der Wert von k ist "+k);
		
	}
}
