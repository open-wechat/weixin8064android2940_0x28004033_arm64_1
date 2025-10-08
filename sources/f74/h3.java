package f74;

import gf5.qu;
import gf5.uu;
import gf5.wu;
import urgen.ur_C563.UR_1EDC;
import urgen.ur_C563.UR_30EB;

/* loaded from: classes9.dex */
public final class h3 {
    public h3(kotlin.jvm.internal.i iVar) {
    }

    public final void a(bd0.p1 instance, u01.g0 params) {
        kotlin.jvm.internal.o.g(instance, "instance");
        kotlin.jvm.internal.o.g(params, "params");
        uu uuVarB0 = params.B0();
        wu wuVar = new wu();
        wuVar.f245916d = instance.f14378d;
        boolean[] zArr = wuVar.f245922m;
        zArr[1] = true;
        wuVar.f245917e = uuVarB0.f245128h[2] ? uuVarB0.f245125e : qu.HybridRouterBizTypeDefault;
        zArr[2] = true;
        wuVar.f245918f = uuVarB0.b();
        zArr[3] = true;
        wuVar.f245919g = uuVarB0.f245127g;
        zArr[4] = true;
        wuVar.f245920h = params.D0();
        zArr[5] = true;
        byte[] byteArray = wuVar.toByteArray();
        kotlin.jvm.internal.o.d(byteArray);
        UR_1EDC.UR_D246(byteArray);
        g3 g3Var = new g3(instance, wuVar);
        int i16 = u01.f0.f368712d;
        String str = zArr[1] ? wuVar.f245916d : "";
        kotlin.jvm.internal.o.f(str, "getPageId(...)");
        UR_30EB.UR_A00B(str, g3Var);
    }
}
