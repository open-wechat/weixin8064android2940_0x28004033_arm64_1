package sy;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.q4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.g6;
import gf5.u5;
import gf5.x5;
import kotlin.jvm.internal.o;
import ph5.b0;

/* loaded from: classes8.dex */
public final class d extends jy.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public boolean a(np.a context, x5 jumpInfo) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        if (!jumpInfo.f246018q[2]) {
            return false;
        }
        String appid = jumpInfo.d().getAppid();
        if (appid == null || appid.length() == 0) {
            String strB = jumpInfo.d().b();
            if (strB == null || strB.length() == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0235  */
    @Override // jy.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(np.a r29, gf5.x5 r30, jy.c r31) {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sy.d.b(np.a, gf5.x5, jy.c):void");
    }

    @Override // jy.b
    public void c(np.a context, x5 jumpInfo, g6 g6Var, jy.c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        u5 u5VarD = jumpInfo.d();
        if (u5VarD != null) {
            if (x8.K0(u5VarD.b())) {
                m2.o("ECS_O.Router.Wxa", "hy: no app username provided", new Object[0]);
            } else {
                m2.j("ECS_O.Router.Wxa", "hy: start preloading attr with " + u5VarD.b(), null);
                String strB = u5VarD.b();
                o.f(strB, "getAppUsername(...)");
                ((q4) n0.c(q4.class)).F6(b0.c(strB));
            }
            ((h4) n0.c(h4.class)).ng(r5.U);
        }
        callback.c();
    }
}
