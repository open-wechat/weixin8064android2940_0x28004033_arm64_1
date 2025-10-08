package rc5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f344351a = {127, 69, 76, 70};

    public static boolean a(String str) throws Throwable {
        byte[] bArr = new byte[4];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (fileInputStream2.read(bArr, 0, 4) != 4) {
                    throw new IOException("Read bytes less than 4");
                }
                int i16 = 0;
                while (true) {
                    byte[] bArr2 = f344351a;
                    if (i16 >= 4) {
                        b.a(fileInputStream2);
                        return true;
                    }
                    if (bArr2[i16] != bArr[i16]) {
                        b.a(fileInputStream2);
                        return false;
                    }
                    i16++;
                }
            } catch (Throwable th6) {
                th = th6;
                fileInputStream = fileInputStream2;
                b.a(fileInputStream);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static byte[] b(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th6;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(fileInputStream.available());
            } catch (Throwable th7) {
                th6 = th7;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th8) {
            fileInputStream = null;
            th6 = th8;
            byteArrayOutputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (-1 == i16) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i16);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray == null) {
                byteArray = "".getBytes();
            }
            b.a(fileInputStream);
            b.a(byteArrayOutputStream);
            return byteArray;
        } catch (Throwable th9) {
            th6 = th9;
            b.a(fileInputStream);
            b.a(byteArrayOutputStream);
            throw th6;
        }
    }

    public static byte[] c(String str, int i16) {
        FileInputStream fileInputStream;
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i16];
                int i17 = 0;
                do {
                    int i18 = fileInputStream.read(bArr, i17, i16 - i17);
                    if (i18 == -1) {
                        break;
                    }
                    i17 += i18;
                } while (i17 < i16);
                if (i17 == 0) {
                    b.a(fileInputStream);
                    return null;
                }
                if (i17 < i16) {
                    byte[] bArr2 = new byte[i17];
                    System.arraycopy(bArr, 0, bArr2, 0, i17);
                    bArr = bArr2;
                }
                b.a(fileInputStream);
                return bArr;
            } catch (Throwable unused) {
                b.a(fileInputStream);
                return null;
            }
        } catch (Throwable unused2) {
            fileInputStream = null;
        }
    }
}
