package ns0;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public abstract class b {
    public static int a(File file, File file2, File file3, int i16) throws IOException {
        int i17;
        if (file == null || file.length() <= 0) {
            return 3;
        }
        if (file2 == null) {
            return 4;
        }
        int i18 = 2;
        if (file3 == null || file3.length() <= 0) {
            return 2;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        int length = (int) file3.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file3);
        try {
            a.c(fileInputStream, bArr, 0, length);
            fileInputStream.close();
            int length2 = (int) file.length();
            byte[] bArr2 = new byte[length2];
            a.c(bufferedInputStream, bArr2, 0, length2);
            bufferedInputStream.close();
            if (length < 32) {
                throw new IOException("Header.len < 32");
            }
            if (bArr[0] != 66 || bArr[1] != 83 || bArr[2] != 68 || bArr[3] != 73 || bArr[4] != 70 || bArr[5] != 70 || bArr[6] != 52 || bArr[7] != 48) {
                throw new IOException("Invalid header signature");
            }
            long jA = a.a(bArr, 8);
            long jA2 = a.a(bArr, 16);
            long jA3 = a.a(bArr, 24);
            if (jA < 0 || jA2 < 0 || jA3 < 0) {
                throw new IOException("Invalid header lengths");
            }
            InputStream inputStreamB = a.b(bArr, 32L, jA);
            long j16 = jA + 32;
            InputStream inputStreamB2 = a.b(bArr, j16, jA2);
            InputStream inputStreamB3 = a.b(bArr, j16 + jA2, -1L);
            byte[] bArr3 = new byte[(int) jA3];
            int[] iArr = new int[3];
            byte[] bArr4 = new byte[8];
            int i19 = 0;
            int i26 = 0;
            while (i19 < jA3) {
                int i27 = 0;
                while (i27 <= i18) {
                    long j17 = 0;
                    while (j17 < 8) {
                        InputStream inputStream = inputStreamB2;
                        InputStream inputStream2 = inputStreamB3;
                        int i28 = inputStreamB.read(bArr4, (int) (j17 + 0), (int) (8 - j17));
                        if (i28 == -1) {
                            throw new IOException("Bzip2 EOF");
                        }
                        j17 += i28;
                        inputStreamB2 = inputStream;
                        inputStreamB3 = inputStream2;
                    }
                    iArr[i27] = (int) a.a(bArr4, 0);
                    i27++;
                    inputStreamB2 = inputStreamB2;
                    inputStreamB3 = inputStreamB3;
                    i18 = 2;
                }
                InputStream inputStream3 = inputStreamB2;
                InputStream inputStream4 = inputStreamB3;
                int i29 = iArr[0];
                if (i19 + i29 > jA3) {
                    throw new IOException("Corrupt by wrong patch file.");
                }
                if (!a.c(inputStream3, bArr3, i19, i29)) {
                    throw new IOException("Corrupt by wrong patch file.");
                }
                int i36 = 0;
                while (true) {
                    i17 = iArr[0];
                    if (i36 >= i17) {
                        break;
                    }
                    int i37 = i26 + i36;
                    if (i37 >= 0 && i37 < length2) {
                        int i38 = i19 + i36;
                        bArr3[i38] = (byte) (bArr3[i38] + bArr2[i37]);
                    }
                    i36++;
                }
                int i39 = i19 + i17;
                int i46 = i26 + i17;
                int i47 = iArr[1];
                int i48 = length2;
                if (i39 + i47 > jA3) {
                    throw new IOException("Corrupt by wrong patch file.");
                }
                if (!a.c(inputStream4, bArr3, i39, i47)) {
                    throw new IOException("Corrupt by wrong patch file.");
                }
                i19 = i39 + iArr[1];
                i26 = i46 + iArr[2];
                inputStreamB3 = inputStream4;
                inputStreamB2 = inputStream3;
                length2 = i48;
                i18 = 2;
            }
            inputStreamB.close();
            inputStreamB2.close();
            inputStreamB3.close();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr3);
                fileOutputStream.close();
                return 1;
            } catch (Throwable th6) {
                fileOutputStream.close();
                throw th6;
            }
        } catch (Throwable th7) {
            fileInputStream.close();
            throw th7;
        }
    }
}
