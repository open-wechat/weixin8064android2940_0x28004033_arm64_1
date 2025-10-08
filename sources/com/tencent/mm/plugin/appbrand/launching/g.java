package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.List;

/* loaded from: classes8.dex */
public final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f79737a;

    public g(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f79737a = runtime;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public List a() {
        return this.f79737a.i0().f258277r.f71039g;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public String b(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return com.tencent.mm.plugin.appbrand.appcache.u9.p(this.f79737a, path);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public boolean c() {
        String appId = getAppId();
        ue.z zVar = ue.y.f372556b;
        if (zVar != null) {
            return zVar.i(appId);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public String getAppId() {
        String str = this.f79737a.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        return str;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.f
    public boolean k() {
        AppBrandRuntime appBrandRuntime = this.f79737a;
        com.tencent.mm.plugin.appbrand.k6 k6Var = appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6 ? (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime : null;
        return k6Var != null && k6Var.L1();
    }
}
