package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;

/* loaded from: classes8.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f79898d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(q4 q4Var) {
        super(0);
        this.f79898d = q4Var;
    }

    @Override // di5.a
    public Object invoke() {
        h4 h4Var = q4.f80186t;
        m6 m6Var = this.f79898d.f80188b;
        com.tencent.mm.plugin.appbrand.appcache.ba wxaPkgStorageRouter = ((PluginAppBrand) bv4.n0.c(PluginAppBrand.class)).getWxaPkgStorageRouter();
        kotlin.jvm.internal.o.f(wxaPkgStorageRouter, "getWxaPkgStorageRouter(...)");
        String appId = m6Var.f79900d;
        m6Var.f79904h.a();
        kotlin.jvm.internal.o.g(appId, "appId");
        return (ph5.z.D(na5.a.f309580c, m6Var.f79902f) && com.tencent.mm.plugin.appbrand.appcache.g0.a(m6Var.f79903g)) ? wxaPkgStorageRouter.f71080b : wxaPkgStorageRouter.f71079a;
    }
}
