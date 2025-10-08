package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class z0 implements cd1.b, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public AppBrandRuntime f76700d;

    /* renamed from: e, reason: collision with root package name */
    public cd1.b f76701e;

    public z0(AppBrandRuntime runtime, cd1.b delegate) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f76700d = runtime;
        this.f76701e = delegate;
        runtime.keep(this);
    }

    @Override // c65.a
    public void dead() {
        this.f76701e = null;
        AppBrandRuntime appBrandRuntime = this.f76700d;
        if (appBrandRuntime != null) {
            appBrandRuntime.Z3(this);
        }
        this.f76700d = null;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        cd1.b bVar = this.f76701e;
        if (bVar != null) {
            bVar.j(i16, str, aVar);
        }
        dead();
    }
}
