package m62;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import r53.a4;
import rg0.j1;
import wq4.b4;

/* loaded from: classes7.dex */
public final class t implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        b4 b4Var;
        if (j1.a() && str != null && map != null) {
            String str2 = (String) map.get(".sysmsg.live.finderliveid");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() == 0) {
                x xVar = x.f302881a;
                StringBuilder sb6 = new StringBuilder("removeTipsBarConsumer liveIdStr empty, xml:");
                sb6.append(yy0.j1.g((p0Var == null || (b4Var = p0Var.f66635a) == null) ? null : b4Var.f395287h));
                m2.j("Finder.FinderLiveTipsBarDataEventReceiver", sb6.toString(), null);
            } else {
                long jY = ah0.v.Y(str2);
                x xVar2 = x.f302881a;
                m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "removeTipsBarConsumer recv liveId:".concat(ah0.v.t(jY)), null);
                dd2.v vVarB = x.b(x.f302881a);
                if (vVarB != null) {
                    vVarB.G0(jY, true);
                }
            }
        }
        return null;
    }
}
