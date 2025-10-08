package o24;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import nt0.a8;
import nt0.n8;

/* loaded from: classes4.dex */
public final class d implements a8 {
    public String a(int i16, boolean z16) {
        if (i16 == 0) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.O());
        sb6.append("vuserpic_");
        sb6.append(Integer.toHexString(i16));
        sb6.append(z16 ? "_HD" : "");
        sb6.append(".png");
        return sb6.toString();
    }

    public final String b(int i16, boolean z16) {
        int i17;
        if (!n8.b().F()) {
            return null;
        }
        if (i16 == 0) {
            i17 = -1;
        } else {
            i17 = 0;
            while (i17 < 32 && (i16 = (i16 >> 1) & Integer.MAX_VALUE) != 0) {
                i17++;
            }
        }
        int i18 = i17 != -1 ? 1 << i17 : 0;
        String strA = i18 == 0 ? null : a(i18, z16);
        if (w6.k(strA)) {
            return strA;
        }
        if (n8.b().F()) {
            long jK1 = x8.k1((Long) n8.b().q().l(66051, null), 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (432000000 <= jCurrentTimeMillis - jK1) {
                n8.b().q().w(66051, Long.valueOf(jCurrentTimeMillis));
                new c();
            }
        }
        return null;
    }

    public String c(int i16) {
        return b(i16, true);
    }
}
