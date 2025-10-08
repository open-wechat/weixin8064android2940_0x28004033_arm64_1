package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.v9;

/* loaded from: classes6.dex */
public final class a0 implements ba1.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f80928a = new a0();

    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) pageView.T1().f70473p;
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) c0Var.getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)).post(new z(c0Var));
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String appId) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(appId, "appId");
        return "Request Force GC";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String appId) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(appId, "appId");
        if (pageView.c1().L.N() == null) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.jsapi.f0 f0VarB = pageView.b(AppBrandSysConfigWC.class);
        kotlin.jvm.internal.o.f(f0VarB, "getConfig(...)");
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) f0VarB;
        if (appBrandSysConfigWC.f258277r.f71036d != 1 && appBrandSysConfigWC.f258277r.f71036d != 2 && !vs4.c.a() && !v9.f182560b) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!i6.a(appId).f73919o) {
                return false;
            }
        }
        return true;
    }
}
