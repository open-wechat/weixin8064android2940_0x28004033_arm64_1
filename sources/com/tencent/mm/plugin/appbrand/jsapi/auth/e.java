package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes4.dex */
public final class e implements o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f74976e;

    public e(String str, di5.a aVar) {
        this.f74975d = str;
        this.f74976e = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o
    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthJSAPIConcurrentQueue", "runTask() done, " + this.f74975d, null);
        this.f74976e.invoke();
    }
}
