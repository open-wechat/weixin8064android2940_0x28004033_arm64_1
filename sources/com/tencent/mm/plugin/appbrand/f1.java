package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.xweb.WebView;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class f1 {
    public static final boolean a(xb container, AppBrandRuntime rt5) {
        boolean z16;
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(rt5, "rt");
        boolean z17 = false;
        if (rt5 instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) {
            return false;
        }
        if (container instanceof s8) {
            z16 = true;
        } else {
            if (container instanceof AppBrandRuntimeContainerWC) {
                Activity activityR = ((AppBrandRuntimeContainerWC) container).r();
                if (activityR == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPersistentRuntimeConfig", "canKeepPersistent, container.activity == NULL", null);
                    return false;
                }
                if (!(activityR instanceof AppBrandPluginUI)) {
                    ConcurrentHashMap concurrentHashMap = v1.f85385a;
                    if (!(AppBrandRuntimeWCAccessible.e(rt5) || rt5.t0())) {
                        AppBrandUI appBrandUI = activityR instanceof AppBrandUI ? (AppBrandUI) activityR : null;
                        if (appBrandUI != null && appBrandUI.A) {
                        }
                    }
                }
                z16 = true;
            }
            z16 = false;
        }
        if (z16 && AppBrandRuntimeWCAccessible.isGame(rt5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPersistentRuntimeConfig", "canKeepPersistent, containerUI[" + container + "], isGame:true", null);
            return true;
        }
        e1 e1Var = new e1(rt5);
        if (z16) {
            if (Boolean.valueOf(WebView.K0() && com.tencent.xweb.z2.k(2003)).booleanValue() || ((Boolean) e1Var.invoke()).booleanValue()) {
                z17 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPersistentRuntimeConfig", "canKeepPersistent, containerUI[" + container + "], return " + z17 + " for appId:" + rt5.f70470m, null);
        return z17;
    }
}
