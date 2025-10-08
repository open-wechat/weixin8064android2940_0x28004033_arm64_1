package xr;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;
import yr.r3;

@cv4.b
/* loaded from: classes6.dex */
public final class o extends bv4.w implements r3 {
    public void aa(p5 p5Var, boolean z16, int i16, String str, boolean z17, boolean z18, String str2) {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        if (p5Var == null) {
            return;
        }
        AppBrandRuntime runtime = p5Var.getRuntime();
        k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
        String str3 = (k6Var == null || (appBrandInitConfigWCA0 = k6Var.a0()) == null) ? null : appBrandInitConfigWCA0.f28806v;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        AppBrandRuntime runtime2 = p5Var.getRuntime();
        k6 k6Var2 = runtime2 instanceof k6 ? (k6) runtime2 : null;
        int iD1 = k6Var2 != null ? k6Var2.D1() : 0;
        w80.v1 v1Var = (w80.v1) bv4.n0.c(w80.v1.class);
        String appId = p5Var.getAppId();
        String strF1 = p5Var.f1();
        ((v80.a) v1Var).getClass();
        com.tencent.mm.plugin.scanner.a.f149319a.b(str4, iD1, appId, z17, strF1, i16, str, z16, z18, str2);
    }
}
