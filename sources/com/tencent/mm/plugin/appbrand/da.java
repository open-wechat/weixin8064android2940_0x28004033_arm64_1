package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class da {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f73146a;

    /* renamed from: b, reason: collision with root package name */
    public String f73147b;

    /* renamed from: c, reason: collision with root package name */
    public int f73148c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f73149d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.w f73150e;

    public da(k6 mHostRuntime) {
        kotlin.jvm.internal.o.g(mHostRuntime, "mHostRuntime");
        this.f73146a = mHostRuntime;
        this.f73147b = "";
        this.f73149d = new AtomicBoolean(false);
        this.f73150e = new ca(this);
    }

    public final boolean a(AppBrandRuntime host, boolean z16, Runnable afterCloseTask) {
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(afterCloseTask, "afterCloseTask");
        xb xbVar = host.f70464e;
        AppBrandRuntime activeRuntime = xbVar != null ? xbVar.getActiveRuntime() : null;
        if (activeRuntime == null || !s31.b.f351673a.c((k6) host)) {
            return false;
        }
        activeRuntime.o(null, afterCloseTask);
        k6 k6Var = (k6) activeRuntime;
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = k6Var.f79175w2.f85928d;
        if (f0Var != null) {
            f0Var.m(13);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "[onCloseEmbedWxaBeforeHostClose] mark down embedded wxa appid for re-show when host back to the front", null);
        if (z16) {
            b(k6Var);
        }
        return true;
    }

    public final void b(k6 k6Var) {
        com.tencent.mm.plugin.appbrand.page.l5 l5VarD0;
        com.tencent.mm.plugin.appbrand.page.p5 pageView;
        xb xbVar;
        String str = k6Var.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        this.f73147b = str;
        com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = this.f73146a.g2();
        boolean z16 = false;
        this.f73148c = h7VarG2 != null ? h7VarG2.hashCode() : 0;
        HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        if (halfScreenConfig.c()) {
            if (halfScreenConfig.D == h21.e2.f258156e) {
                z16 = true;
            }
        }
        k6 k6Var2 = (z16 && (xbVar = k6Var.f70464e) != null && xbVar.m(k6Var)) ? (k6) xbVar.i(k6Var) : null;
        if (k6Var2 == null || (l5VarD0 = k6Var2.d0()) == null || (pageView = l5VarD0.getPageView()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "addOnDestroyListener for page view[" + pageView.hashCode() + ']', null);
        pageView.n(this.f73150e);
        pageView.f(this.f73150e);
    }
}
