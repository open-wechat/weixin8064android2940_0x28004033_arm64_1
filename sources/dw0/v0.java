package dw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes7.dex */
public abstract class v0 {
    public static int a(String str) {
        int iZ;
        if (str == null) {
            return 0;
        }
        nh5.a.g(null, str.length() >= 0);
        if (new r6(z7.a(str)).m() && ((int) r1.z()) - 6 > 0) {
            return iZ;
        }
        return 0;
    }

    public static int b(String str, boolean z16) {
        if (x8.K0(str)) {
            return -1;
        }
        if (d(v55.p.f378949j, str, 0, z16)) {
            return 0;
        }
        return e(str, 0, z16) ? 2 : 1;
    }

    public static int c(i8 i8Var, String str) {
        int iZ;
        int iZ2;
        String strSb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8Var, str, false);
        int iB = b(strSb, true);
        if (iB == 0) {
            return a(strSb);
        }
        if (iB == 1) {
            nh5.a.g(null, strSb.length() >= 0);
            r6 r6Var = new r6(z7.a(strSb));
            if (r6Var.m() && (iZ = (int) r6Var.z()) > 0) {
                return iZ;
            }
            return 0;
        }
        if (iB != 2) {
            return a(strSb);
        }
        nh5.a.g(null, strSb.length() >= 0);
        r6 r6Var2 = new r6(z7.a(strSb));
        if (r6Var2.m() && (iZ2 = (int) r6Var2.z()) > 0) {
            return iZ2;
        }
        return 0;
    }

    public static boolean d(v55.p pVar, String str, int i16, boolean z16) throws Throwable {
        RandomAccessFile randomAccessFileC;
        byte[] bArr;
        RandomAccessFile randomAccessFile = null;
        if (!z16) {
            str = i16 == 0 ? ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(pVar, str, false) : null;
        }
        try {
            try {
                randomAccessFileC = w6.C(str, false);
                try {
                    bArr = new byte[6];
                } catch (FileNotFoundException unused) {
                    randomAccessFile = randomAccessFileC;
                    e8.c(randomAccessFile);
                    return false;
                } catch (IOException e16) {
                    e = e16;
                    randomAccessFile = randomAccessFileC;
                    m2.n("MicroMsg.VoiceFile", e, "", new Object[0]);
                    e8.c(randomAccessFile);
                    return false;
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFile = randomAccessFileC;
                    e8.c(randomAccessFile);
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
            } catch (IOException e17) {
                e = e17;
            }
            if (randomAccessFileC.read(bArr, 0, 6) == -1) {
                m2.e("MicroMsg.VoiceFile", "read amr file header failed!", null);
                e8.c(randomAccessFileC);
                return false;
            }
            String str2 = new String(bArr);
            m2.j("MicroMsg.VoiceFile", "isAmrHeader voice file headHex:|%s| headStr:|%s| AmrFileOperator.AMR_NB_HEAD:|%s|", x8.j(bArr), str2, "#!AMR\n");
            if (str2.endsWith("#!AMR\n")) {
                e8.c(randomAccessFileC);
                return true;
            }
            e8.c(randomAccessFileC);
            return false;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static boolean e(String str, int i16, boolean z16) {
        byte[] bArr;
        RandomAccessFile randomAccessFileC = null;
        if (!z16) {
            if (i16 == 0) {
                str = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, str, false);
            } else {
                if (i16 == 1) {
                    m2.e("MicroMsg.VoiceFile", "isSilkHeader usertype error, TYPE_RECOGNIZER_BIZ fileName:%s", str);
                    return false;
                }
                str = null;
            }
        }
        try {
            randomAccessFileC = w6.C(str, false);
            bArr = new byte[9];
            randomAccessFileC.seek(1L);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            e8.c(randomAccessFileC);
            throw th6;
        }
        if (randomAccessFileC.read(bArr, 0, 9) == -1) {
            e8.c(randomAccessFileC);
            return false;
        }
        String str2 = new String(bArr);
        m2.j("MicroMsg.VoiceFile", "isSilkHeader voice file headHex:|%s| headStr:|%s| AmrFileOperator.AMR_NB_HEAD:|%s|", x8.j(bArr), str2, "#!SILK_V3");
        if (str2.endsWith("#!SILK_V3")) {
            e8.c(randomAccessFileC);
            return true;
        }
        e8.c(randomAccessFileC);
        return false;
    }
}
