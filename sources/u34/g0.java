package u34;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.n8;
import nt0.x1;
import p53.u0;

/* loaded from: classes7.dex */
public abstract class g0 {
    static {
        int i16 = a.f369585a;
    }

    public static String a(Context context, String str) {
        d3 d3VarN;
        if (x8.K0(str) || (d3VarN = ((o3) n8.b().r()).n(str, true)) == null) {
            return null;
        }
        if (d3.E4(str)) {
            return x8.K0(d3VarN.S0()) ? context.getString(R.string.jot) : d3VarN.k2();
        }
        ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
        return x1.c(str);
    }
}
