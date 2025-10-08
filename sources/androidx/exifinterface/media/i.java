package androidx.exifinterface.media;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public abstract class i {
    public static String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (byte b16 : bArr) {
            sb6.append(String.format("%02x", Byte.valueOf(b16)));
        }
        return sb6.toString();
    }

    public static void b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e16) {
                throw e16;
            } catch (Exception unused) {
            }
        }
    }

    public static long[] c(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            jArr[i16] = iArr[i16];
        }
        return jArr;
    }

    public static int d(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i16 = 0;
        while (true) {
            int i17 = inputStream.read(bArr);
            if (i17 == -1) {
                return i16;
            }
            i16 += i17;
            outputStream.write(bArr, 0, i17);
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i16) throws IOException {
        byte[] bArr = new byte[8192];
        while (i16 > 0) {
            int iMin = Math.min(i16, 8192);
            int i17 = inputStream.read(bArr, 0, iMin);
            if (i17 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i16 -= i17;
            outputStream.write(bArr, 0, i17);
        }
    }
}
