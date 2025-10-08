package ez0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: classes10.dex */
public abstract class c {
    public static boolean a(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        InputStream inputStreamF = null;
        try {
            try {
                inputStreamF = w6.F(str);
                byte[] bArr = new byte[8];
                if (inputStreamF.read(bArr, 0, 8) < 8) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e16) {
                        m2.n("MicroMsg.AtomUtil", e16, "", new Object[0]);
                    }
                    return false;
                }
                int iE = e(bArr, 0);
                if (e(bArr, 4) != a.f224611e || iE <= 0) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e17) {
                        m2.n("MicroMsg.AtomUtil", e17, "", new Object[0]);
                    }
                    return false;
                }
                try {
                    inputStreamF.close();
                } catch (IOException e18) {
                    m2.n("MicroMsg.AtomUtil", e18, "", new Object[0]);
                }
                return true;
            } catch (Exception e19) {
                m2.n("MicroMsg.AtomUtil", e19, "", new Object[0]);
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException e26) {
                        m2.n("MicroMsg.AtomUtil", e26, "", new Object[0]);
                    }
                }
                return false;
            }
        } catch (Throwable th6) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException e27) {
                    m2.n("MicroMsg.AtomUtil", e27, "", new Object[0]);
                }
            }
            throw th6;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [ez0.a, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ez0.a] */
    public static a b(RandomAccessFile randomAccessFile, byte[] bArr, int i16) throws IOException {
        ?? A = 0;
        try {
            int i17 = randomAccessFile.read(bArr);
            while (i17 >= 8) {
                int iE = e(bArr, 0);
                int iE2 = e(bArr, 4);
                if (iE2 == i16) {
                    A = h.a(iE, iE2, randomAccessFile.getFilePointer() - i17, 0L);
                    return A;
                }
                if (iE2 == a.f224612f || iE2 == a.f224616j) {
                    i17 = randomAccessFile.read(bArr);
                } else {
                    if (!h(randomAccessFile, iE - 8)) {
                        return null;
                    }
                    i17 = randomAccessFile.read(bArr);
                }
            }
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.AtomUtil", e16, "", new Object[0]);
            m2.e("MicroMsg.AtomUtil", "find Atom error: " + e16.toString(), A);
            return A;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [ez0.a, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ez0.a] */
    public static a c(RandomAccessFile randomAccessFile, byte[] bArr, int i16, long j16) throws IOException {
        ?? A = 0;
        try {
            int i17 = randomAccessFile.read(bArr);
            int i18 = i17;
            while (i17 >= 8) {
                if (j16 > 0 && j16 <= i18) {
                    return null;
                }
                int iE = e(bArr, 0);
                int iE2 = e(bArr, 4);
                if (iE2 == i16) {
                    A = h.a(iE, iE2, randomAccessFile.getFilePointer() - i17, 0L);
                    return A;
                }
                if (iE2 == a.f224612f || iE2 == a.f224616j) {
                    i17 = randomAccessFile.read(bArr);
                } else {
                    int i19 = iE - 8;
                    if (!h(randomAccessFile, i19)) {
                        return null;
                    }
                    i18 += i19;
                    i17 = randomAccessFile.read(bArr);
                }
                i18 += i17;
            }
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.AtomUtil", e16, "", new Object[0]);
            m2.e("MicroMsg.AtomUtil", "find Atom error: " + e16.toString(), A);
            return A;
        }
    }

    public static int d(String str) {
        int length = str.length();
        int iCharAt = 0;
        for (int i16 = 0; i16 < length; i16++) {
            iCharAt = (iCharAt << 8) | str.charAt(i16);
        }
        return iCharAt;
    }

    public static int e(byte[] bArr, int i16) {
        int i17 = i16 + 1;
        int i18 = i17 + 1;
        int i19 = ((bArr[i16] & 255) << 24) | ((bArr[i17] & 255) << 16);
        int i26 = i18 + 1;
        return (bArr[i26] & 255) | i19 | ((bArr[i18] & 255) << 8);
    }

    public static long f(byte[] bArr, int i16) {
        long j16 = (bArr[i16] & 255) << 56;
        int i17 = i16 + 1 + 1 + 1;
        long j17 = j16 | ((bArr[r0] & 255) << 48) | ((bArr[r8] & 255) << 40);
        long j18 = j17 | ((bArr[i17] & 255) << 32);
        long j19 = j18 | ((bArr[r8] & 255) << 24);
        long j26 = j19 | ((bArr[r2] & 255) << 16);
        int i18 = i17 + 1 + 1 + 1 + 1;
        return (bArr[i18] & 255) | j26 | ((bArr[r8] & 255) << 8);
    }

    public static long g(byte[] bArr, int i16) {
        byte[] bArr2 = new byte[8];
        Arrays.fill(bArr2, (byte) 0);
        System.arraycopy(bArr, i16, bArr2, 4, 4);
        return f(bArr2, 0);
    }

    public static boolean h(RandomAccessFile randomAccessFile, long j16) {
        long jSkipBytes = 0;
        while (j16 > 2147483647L) {
            jSkipBytes += randomAccessFile.skipBytes(Integer.MAX_VALUE);
            j16 -= 2147483647L;
        }
        return jSkipBytes + ((long) randomAccessFile.skipBytes((int) j16)) == j16;
    }
}
