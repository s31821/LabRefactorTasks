package ex5;

public class CsvWriter {
	public CsvWriter() {
	}

//	public void write(String[][] lines) {
//		for (int i = 0; i < lines.length; i++)
//			writeLine(lines[i]);
//	}
//
//	private void writeLine(String[] fields) {
//		if (fields.length == 0)
//			System.out.println();
//		else {
//			writeField(fields[0]);
//
//			for (int i = 1; i < fields.length; i++) {
//				System.out.print(",");
//				writeField(fields[i]);
//			}
//			System.out.println();
//		}
//	}

//	private void writeField(String field) {
//		if (field.indexOf(',') != -1 || field.indexOf('\"') != -1)
//			writeQuoted(field);
//		else
//			System.out.print(field);
//	}
//private void writeQuoted(String field) {
//	System.out.print('\"');
//	for (int i = 0; i < field.length(); i++) {
//		char c = field.charAt(i);
//		if (c == '\"')
//			System.out.print("\"\"");
//		else
//			System.out.print(c);
//	}
//	System.out.print('\"');
//}
	//Unnecessary division into multiple methods, condensed into one
	public void write(String[][] lines){
		for (int i = 0; i < lines.length; i++){
			if (lines[i].length == 0){
				System.out.println();
			}
			else {
				if (lines[i][0].indexOf(',') != -1 || lines[i][0].indexOf('\"') != -1){
					System.out.print('\"');
					for (int o = 0; o < lines[i][0].length(); o++) {
						char c = lines[i][0].charAt(o);
						if (c == '\"')
							System.out.print("\"\"");
						else
							System.out.print(c);
					}
					System.out.print('\"');
				}
				else{
					System.out.print(lines[i][0]);
				}
				for (int j = 1; i < lines[i].length; i++) {
					System.out.print(",");
					if (lines[i][j].indexOf(',') != -1 || lines[i][j].indexOf('\"') != -1){
						System.out.print('\"');
						for (int o = 0; o < lines[i][j].length(); o++) {
							char c = lines[i][j].charAt(o);
							if (c == '\"')
								System.out.print("\"\"");
							else
								System.out.print(c);
						}
						System.out.print('\"');
					}
					else{
						System.out.print(lines[i][j]);
					}

				}
				System.out.println();
			}
		}
	}
}