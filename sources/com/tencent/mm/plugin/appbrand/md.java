package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class md extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ nd f80815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(nd ndVar) {
        super(0);
        this.f80815d = ndVar;
    }

    @Override // di5.a
    public Object invoke() {
        final nd ndVar = this.f80815d;
        return new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.appbrand.RuntimeEmbeddingPageHostImpl$onEmbeddingPageLifecycleStateChanged$2$1
            @Override // androidx.lifecycle.v
            public final void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m event) {
                kotlin.jvm.internal.o.g(yVar, "<anonymous parameter 0>");
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "receive lifecycle event(" + event + ") for host:" + ndVar.f81084a + " from embeddingPage:" + ndVar.f81087d, null);
                int i16 = ld.f80586a[event.ordinal()];
                if (i16 == 1) {
                    nd ndVar2 = ndVar;
                    if (ndVar2.f81084a.U) {
                        return;
                    }
                    ((AppBrandRuntime$$l) ndVar2.f81085b).f70509a.M();
                    return;
                }
                if (i16 != 2) {
                    return;
                }
                nd ndVar3 = ndVar;
                if (ndVar3.f81084a.U) {
                    kd kdVar = ndVar3.f81087d;
                    kotlin.jvm.internal.o.d(kdVar);
                    w0 w0VarN8 = kdVar.n8();
                    if (w0VarN8 != null) {
                        x0.g(ndVar.f81084a.f70470m, w0VarN8);
                    }
                    ((AppBrandRuntime$$m) ndVar.f81086c).f70510a.J(false);
                }
            }
        };
    }
}
