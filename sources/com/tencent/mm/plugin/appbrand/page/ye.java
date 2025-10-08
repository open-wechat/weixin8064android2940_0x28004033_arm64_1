package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class ye implements r4, com.tencent.mm.plugin.appbrand.s9 {

    /* renamed from: a, reason: collision with root package name */
    public final r4 f82199a;

    /* renamed from: b, reason: collision with root package name */
    public final ge.n f82200b;

    /* renamed from: c, reason: collision with root package name */
    public final je.c f82201c;

    public ye(r4 origin, ge.n runtime) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f82199a = origin;
        this.f82200b = runtime;
        this.f82201c = new je.c(new xe(this), 2);
        com.tencent.mm.plugin.appbrand.t9.c(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void a() {
        this.f82201c.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void b() {
        this.f82201c.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void c(String str, Object obj) {
        this.f82199a.c(str, obj);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void cancel() {
        this.f82199a.cancel();
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void d() {
        this.f82201c.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r4
    public void setAnimationEnabled(boolean z16) {
        this.f82199a.setAnimationEnabled(z16);
    }
}
