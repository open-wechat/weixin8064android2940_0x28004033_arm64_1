package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes8.dex */
public final class e1 implements d1 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.j0 f28915a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.r f28916b;

    public e1(com.tencent.mm.plugin.appbrand.jsruntime.j0 contextManager) {
        kotlin.jvm.internal.o.g(contextManager, "contextManager");
        this.f28915a = contextManager;
        this.f28916b = ((com.tencent.mm.plugin.appbrand.jsruntime.b) contextManager).F0();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.d1
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.r context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) this.f28916b).C0(context, "WeixinJSContext");
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.d1
    public void b() {
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28915a).K0()).C0(this.f28916b, "WeixinJSContext");
    }
}
