package am5;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class i {
    public static String a(int i16) {
        if (i16 < 1000 || i16 >= 5000) {
            return "Code must be in range [1000,5000): " + i16;
        }
        if ((i16 < 1004 || i16 > 1006) && (i16 < 1012 || i16 > 2999)) {
            return null;
        }
        return "Code " + i16 + " is reserved and may not be used.";
    }

    public static void b(bm5.i iVar, byte[] bArr) {
        long j16;
        int length = bArr.length;
        int i16 = 0;
        do {
            byte[] bArr2 = iVar.f17057h;
            int i17 = iVar.f17058i;
            int i18 = iVar.f17059m;
            while (true) {
                if (i17 >= i18) {
                    break;
                }
                int i19 = i16 % length;
                bArr2[i17] = (byte) (bArr2[i17] ^ bArr[i19]);
                i17++;
                i16 = i19 + 1;
            }
            long j17 = iVar.f17056g;
            bm5.k kVar = iVar.f17053d;
            o.d(kVar);
            if (!(j17 != kVar.f17066e)) {
                throw new IllegalStateException("no more bytes".toString());
            }
            j16 = iVar.f17056g;
        } while (iVar.a(j16 == -1 ? 0L : j16 + (iVar.f17059m - iVar.f17058i)) != -1);
    }
}
