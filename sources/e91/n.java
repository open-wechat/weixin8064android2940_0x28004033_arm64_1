package e91;

import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import wq4.q37;
import wq4.y17;

/* loaded from: classes8.dex */
public abstract class n {
    public static y17 a(AppBrandLaunchReferrer appBrandLaunchReferrer) {
        y17 y17Var = null;
        if (appBrandLaunchReferrer == null) {
            return null;
        }
        int i16 = appBrandLaunchReferrer.f72894d;
        if (1 == i16 || 5 == i16 || 4 == i16 || 2 == i16) {
            y17Var = new y17();
            y17Var.f414850d = appBrandLaunchReferrer.f72895e;
            y17Var.f414851e = appBrandLaunchReferrer.f72901n;
            y17Var.f414852f = appBrandLaunchReferrer.f72900m;
        }
        if (appBrandLaunchReferrer.f72901n != 0) {
            if (y17Var == null) {
                y17Var = new y17();
            }
            y17Var.f414851e = appBrandLaunchReferrer.f72901n;
        }
        return y17Var;
    }

    public static q37 b(AppBrandLaunchReferrer appBrandLaunchReferrer) {
        if (appBrandLaunchReferrer == null || 2 != appBrandLaunchReferrer.f72894d) {
            return null;
        }
        q37 q37Var = new q37();
        q37Var.f407989d = appBrandLaunchReferrer.f72895e;
        q37Var.f407990e = appBrandLaunchReferrer.f72899i;
        return q37Var;
    }
}
