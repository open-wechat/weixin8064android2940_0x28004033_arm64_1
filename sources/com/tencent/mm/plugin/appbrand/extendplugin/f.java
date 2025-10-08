package com.tencent.mm.plugin.appbrand.extendplugin;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class f {
    public static final boolean a(ze.f fVar) {
        r11.h hVar;
        o.g(fVar, "<this>");
        l lVarL = fVar.l();
        p5 p5Var = lVarL instanceof p5 ? (p5) lVarL : null;
        if (p5Var == null) {
            m2.e("MicroMsg.AppBrandInvokeContextExt", "isPageInForeground, pageView is null", null);
            return false;
        }
        boolean z16 = p5Var.R;
        r11.b bVar = r11.b.FOREGROUND;
        AppBrandRuntime runtime = p5Var.getRuntime();
        boolean z17 = bVar == ((runtime == null || (hVar = runtime.M) == null) ? null : hVar.b());
        m2.j("MicroMsg.AppBrandInvokeContextExt", "isPageInForeground, isPageInForeground: " + z16 + ", isRuntimeInForeground: " + z17, null);
        return z16 && z17;
    }
}
