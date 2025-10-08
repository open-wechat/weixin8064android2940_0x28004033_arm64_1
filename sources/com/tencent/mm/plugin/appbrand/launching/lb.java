package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes6.dex */
public final class lb extends db {

    /* renamed from: h, reason: collision with root package name */
    public final long f79892h;

    public lb(long j16) {
        this.f79892h = j16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return Boolean.valueOf(com.tencent.luggage.sdk.jsapi.component.service.s1.f29035a.a(this.f79892h, 10000L, "ilinkres_ae0cf48a"));
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckDependLib";
    }
}
