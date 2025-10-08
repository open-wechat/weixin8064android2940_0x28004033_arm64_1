package od;

import android.app.Activity;
import android.view.WindowInsets;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import hd.p;
import hd.r;
import zc1.z;

/* loaded from: classes8.dex */
public abstract class b {
    public static int a(x xVar) {
        WindowInsets windowInsetsB;
        int stableInsetTop;
        if (xVar.getRuntime() != null && xVar.H0(hd.a.class) != null) {
            if (((p) xVar.H0(p.class)) == null || !(xVar.C instanceof r0)) {
                m2.n("MicroMsg.WAGameCommonUtil", new r(), "hy: not game service", new Object[0]);
            } else {
                Activity activityP0 = xVar.p0();
                if (activityP0 != null && (windowInsetsB = ck.b(activityP0)) != null && (stableInsetTop = windowInsetsB.getStableInsetTop()) > 0) {
                    return z.e(stableInsetTop);
                }
            }
        }
        return 0;
    }
}
