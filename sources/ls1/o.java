package ls1;

import android.util.Pair;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public abstract class o {
    public static byte[] a(r6 r6Var) throws Throwable {
        Pair pairE;
        Throwable th6;
        RandomAccessFile randomAccessFileC;
        if (r6Var == null) {
            return null;
        }
        RandomAccessFile randomAccessFileC2 = w6.C(r6Var.t(), false);
        if (r6Var.m() && r6Var.x()) {
            try {
                randomAccessFileC = w6.C(r6Var.t(), false);
            } catch (Throwable th7) {
                th6 = th7;
                randomAccessFileC = null;
            }
            try {
                pairE = e.e(randomAccessFileC);
                if (p.c(randomAccessFileC, ((Long) pairE.second).longValue())) {
                    throw new d("ZIP64 APK not supported");
                }
                randomAccessFileC.close();
            } catch (Throwable th8) {
                th6 = th8;
                if (randomAccessFileC != null) {
                    randomAccessFileC.close();
                }
                throw th6;
            }
        } else {
            pairE = null;
        }
        randomAccessFileC2.seek((((Long) pairE.second).longValue() + 22) - 2);
        byte[] bArr = new byte[2];
        randomAccessFileC2.readFully(bArr);
        int i16 = ((bArr[1] << 8) & 65280) + (bArr[0] & 255);
        if (i16 == 0) {
            randomAccessFileC2.close();
            return null;
        }
        byte[] bArr2 = new byte[i16];
        randomAccessFileC2.read(bArr2);
        randomAccessFileC2.close();
        return bArr2;
    }
}
