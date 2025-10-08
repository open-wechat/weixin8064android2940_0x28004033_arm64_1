package vm5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f384692a = new byte[4096];

    public static int a(InputStream inputStream, byte[] bArr, int i16, int i17) throws IOException {
        int i18;
        if (i17 < 0 || i16 < 0 || (i18 = i17 + i16) > bArr.length || i18 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i19 = 0;
        while (i19 != i17) {
            int i26 = inputStream.read(bArr, i16 + i19, i17 - i19);
            if (i26 == -1) {
                break;
            }
            i19 += i26;
        }
        return i19;
    }

    public static long b(InputStream inputStream, long j16) throws IOException {
        int iA;
        long j17 = j16;
        while (j17 > 0) {
            long jSkip = inputStream.skip(j17);
            if (jSkip == 0) {
                break;
            }
            j17 -= jSkip;
        }
        while (j17 > 0 && (iA = a(inputStream, f384692a, 0, (int) Math.min(j17, 4096L))) >= 1) {
            j17 -= iA;
        }
        return j16 - j17;
    }
}
