package b43;

import android.app.Activity;

/* loaded from: classes6.dex */
public final class q0 extends l23.b0 {

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsapi.f f11903e;

    /* renamed from: f */
    public final String f11904f;

    public q0(com.tencent.mm.plugin.appbrand.jsapi.f jsapi, String appId) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f11903e = jsapi;
        this.f11904f = appId;
    }

    @Override // l23.c0
    public String f() {
        String strK = this.f11903e.k();
        kotlin.jvm.internal.o.f(strK, "getName(...)");
        return strK;
    }

    @Override // l23.b0
    public l23.b0 q() {
        return new q0(this.f11903e, this.f11904f);
    }

    @Override // l23.b0
    public void s(l23.a0 data) {
        Activity activityB;
        kotlin.jvm.internal.o.g(data, "data");
        l23.e eVar = this.f295323a;
        if (eVar == null || (activityB = eVar.B()) == null) {
            r().invoke(h(4096, "Run UI jsapi without activity context provide"));
            return;
        }
        p pVar = new p(activityB, this.f11904f, r());
        com.tencent.mm.plugin.appbrand.jsapi.f fVar = this.f11903e;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<com.tencent.mm.plugin.appbrand.jsapi.AppBrandComponent>");
        fVar.A(pVar, data, 0);
    }
}
