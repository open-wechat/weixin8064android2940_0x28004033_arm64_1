package se4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a */
    public static long f355208a;

    public static void a(String str, int i16, int i17) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f355208a > 1000) {
            f355208a = jCurrentTimeMillis;
            n1 cVar = null;
            if (!x8.K0(str)) {
                if (str.startsWith("sns_aa_")) {
                    cVar = new e(str, i16, i17);
                } else if (str.startsWith("sns_tf_")) {
                    cVar = new h(str, i16, i17);
                } else if (str.startsWith("sns_ff_")) {
                    cVar = new g(str, i16, i17);
                } else if (str.startsWith("sns_")) {
                    cVar = new f(str, i16, i17);
                } else if (str.startsWith("ts_")) {
                    cVar = new j(str, i16, i17);
                } else if (str.startsWith("up_")) {
                    cVar = new k(str, i16, i17);
                } else if (str.startsWith("seb_ff_")) {
                    cVar = new d(str, i16, i17);
                } else if (str.startsWith("tax_")) {
                    cVar = new i(str, i16, i17);
                } else if (str.startsWith("dc_")) {
                    cVar = new c(str, i16, i17);
                }
            }
            if (cVar != null) {
                j1.i();
                j1.n().f345592b.g(cVar);
            }
        }
    }
}
