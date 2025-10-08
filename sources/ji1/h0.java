package ji1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class h0 {
    public static void a(boolean z16, boolean z17, boolean z18) {
        zh1.x xVarDa = ((vt.i0) ((wt.e0) n0.c(wt.e0.class))).da();
        if (xVarDa == null) {
            m2.j("MicroMsg.FloatBallVisibilityUtil", "operateFloatBall, service is null", null);
            return;
        }
        if (z16) {
            if (z18) {
                xVarDa.e(z17);
                return;
            } else {
                xVarDa.z(z17);
                return;
            }
        }
        m2.o("MicroMsg.FloatBallVisibilityUtil", "operateFloatBall, show float ball, mark:%s", Boolean.valueOf(z18));
        if (z18) {
            xVarDa.x(z17);
        } else {
            xVarDa.B0(z17);
        }
    }

    public static void b() {
        a(false, true, true);
    }
}
