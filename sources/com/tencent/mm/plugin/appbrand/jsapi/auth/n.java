package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;

/* loaded from: classes8.dex */
public final class n implements o {

    /* renamed from: d, reason: collision with root package name */
    public final n0 f75176d;

    /* renamed from: e, reason: collision with root package name */
    public final oe f75177e;

    /* renamed from: f, reason: collision with root package name */
    public final long f75178f;

    /* renamed from: g, reason: collision with root package name */
    public a f75179g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f75180h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f75181i;

    public n(n0 api, oe invokeContext, long j16) {
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        this.f75176d = api;
        this.f75177e = invokeContext;
        this.f75178f = j16;
        if (j16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthWithTimeoutListener", "start timeout timer:" + j16 + " ms", null);
            new com.tencent.mm.sdk.platformtools.e4(new m(this), false).c(j16, j16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o
    public void a() {
        StringBuilder sb6 = new StringBuilder("onAuthResult queueListener null:");
        sb6.append(this.f75179g == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthWithTimeoutListener", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f75181i;
        if (e4Var != null) {
            e4Var.d();
            this.f75181i = null;
        }
        a aVar = this.f75179g;
        if (aVar != null) {
            aVar.a();
        }
    }
}
