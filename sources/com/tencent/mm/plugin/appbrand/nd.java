package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public abstract class nd implements jd {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f81084a;

    /* renamed from: b, reason: collision with root package name */
    public final mc f81085b;

    /* renamed from: c, reason: collision with root package name */
    public final lc f81086c;

    /* renamed from: d, reason: collision with root package name */
    public kd f81087d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f81088e;

    public nd(AppBrandRuntime hostRuntime, mc originResumeFn, lc originPauseFn) {
        kotlin.jvm.internal.o.g(hostRuntime, "hostRuntime");
        kotlin.jvm.internal.o.g(originResumeFn, "originResumeFn");
        kotlin.jvm.internal.o.g(originPauseFn, "originPauseFn");
        this.f81084a = hostRuntime;
        this.f81085b = originResumeFn;
        this.f81086c = originPauseFn;
        this.f81088e = oh5.h.a(new md(this));
    }

    public final void a(kd kdVar) {
        if (kdVar != null) {
            kd kdVar2 = this.f81087d;
            if (kdVar2 != null && kdVar2.compareTo(kdVar) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "detachEmbeddingPage for host:" + this.f81084a + ", embeddingPage:" + kdVar, null);
                this.f81087d = null;
                kdVar.getLifecycle().c((androidx.lifecycle.v) ((oh5.n) this.f81088e).getValue());
                kdVar.W2(this);
            }
        }
    }
}
