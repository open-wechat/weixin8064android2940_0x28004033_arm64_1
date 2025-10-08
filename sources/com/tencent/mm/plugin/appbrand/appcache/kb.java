package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class kb implements wa {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f71246a;

    public kb(AppBrandRuntime appBrandRuntime) {
        this.f71246a = appBrandRuntime;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public boolean a() {
        this.f71246a.getClass();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public void b(h21.n0 n0Var) {
        ((com.tencent.mm.plugin.appbrand.m2) this.f71246a.D).add(n0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public WxaPkgWrappingInfo c() {
        return ((h21.o0) this.f71246a.b(h21.o0.class)).f258277r;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.wa
    public String getAppId() {
        return this.f71246a.f70470m;
    }
}
