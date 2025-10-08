package je;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class b {
    public static final AppBrandInitConfig a(c0 c0Var) {
        o.g(c0Var, "<this>");
        AppBrandInitConfig appBrandInitConfigA0 = c0Var.getRuntime().a0();
        o.f(appBrandInitConfigA0, "getInitConfig(...)");
        return appBrandInitConfigA0;
    }
}
