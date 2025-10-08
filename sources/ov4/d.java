package ov4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public abstract class d {
    public static int a(InputStream inputStream) throws IOException {
        return (c(inputStream) << 8) | c(inputStream);
    }

    public static long b(InputStream inputStream) {
        return c(inputStream) | (c(inputStream) << 8) | (c(inputStream) << 16) | (c(inputStream) << 24);
    }

    public static int c(InputStream inputStream) throws IOException {
        int i16 = inputStream.read();
        if (i16 != -1) {
            return i16;
        }
        throw new IOException("EOF");
    }

    public static void d(InputStream inputStream, byte[] bArr, int i16, int i17) throws IOException {
        if (i17 < 0) {
            throw new IllegalArgumentException("length must be >= 0");
        }
        int i18 = 0;
        while (i18 < i17) {
            int i19 = inputStream.read(bArr, i16 + i18, i17 - i18);
            if (i18 == -1) {
                throw new IOException("EOF");
            }
            i18 += i19;
        }
    }

    public static void e(InputStream inputStream, long j16) throws IOException {
        while (true) {
            long jSkip = inputStream.skip(j16);
            if (jSkip <= 0) {
                break;
            } else {
                j16 -= jSkip;
            }
        }
        if (j16 != 0) {
            throw new IOException("Unable to skip");
        }
    }
}
