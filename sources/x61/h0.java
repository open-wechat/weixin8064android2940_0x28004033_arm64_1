package x61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(com.tencent.mm.plugin.appbrand.y component, Map data) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        AppBrandRuntime runtime = component.getRuntime();
        AppBrandInitConfig appBrandInitConfigA0 = runtime != null ? runtime.a0() : null;
        if (appBrandInitConfigA0 == null) {
            m2.j("JsApiGetSystemInfoWC", "initConfig is null, return", null);
            return;
        }
        if (appBrandInitConfigA0 instanceof AppBrandInitConfigWC) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfigA0;
            if (appBrandInitConfigWC.D1.c()) {
                HalfScreenConfig halfScreenConfig = appBrandInitConfigWC.D1;
                if (!halfScreenConfig.f72943n && halfScreenConfig.f72936d == -1) {
                    return;
                }
                m2.j("JsApiGetSystemInfoWC", "half screen mode, force [screenTop] and [statusBarHeight] to 0", null);
                if (appBrandInitConfigWC.D1.W) {
                    m2.j("JsApiGetSystemInfoWC", "half screen mode, enableExpandToStatusBarTop", null);
                } else {
                    data.put("screenTop", 0);
                    data.put("statusBarHeight", 0);
                }
            }
        }
    }
}
