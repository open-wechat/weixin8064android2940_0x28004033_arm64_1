package k21;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public abstract class t {
    public static final void a(AppBrandInitConfigWC initConfigWC) {
        kotlin.jvm.internal.o.g(initConfigWC, "initConfigWC");
        if (initConfigWC.f28805u1 != null) {
            initConfigWC.D1 = HalfScreenConfig.Y;
            initConfigWC.Y = false;
            initConfigWC.U1 = false;
            initConfigWC.E1 = false;
        }
    }

    public static final boolean b(k6 appBrandRuntimeWC) {
        kotlin.jvm.internal.o.g(appBrandRuntimeWC, "appBrandRuntimeWC");
        AppBrandInitConfigWC appBrandInitConfigWCA0 = appBrandRuntimeWC.a0();
        kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
        return c(appBrandInitConfigWCA0);
    }

    public static final boolean c(AppBrandInitConfigWC initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        return (initConfig.f28805u1 == null || !initConfig.k() || vt0.h.f385975a.b(initConfig.f28810x, initConfig.f72848d)) ? false : true;
    }
}
