package cb1;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class i2 extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    public static final int CTRL_INDEX = 1374;
    public static final String NAME = "onMenuButtonBoundingClientRectWeightChange";

    public final void x(t8 t8Var) {
        if (t8Var == null) {
            return;
        }
        p5 p5VarA = pf.a(t8Var);
        if (p5VarA != null) {
            try {
                mapA = t8Var.e0().shouldInLargeScreenCompatMode() ? a1.a(pf.b(t8Var)) : null;
                if (mapA == null) {
                    mapA = a1.b(p5VarA);
                }
                if (mapA != null) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } catch (Exception unused) {
            }
        }
        if (mapA == null) {
            mapA = a1.a(pf.b(t8Var));
        }
        t(mapA);
        u(t8Var);
        m();
    }
}
