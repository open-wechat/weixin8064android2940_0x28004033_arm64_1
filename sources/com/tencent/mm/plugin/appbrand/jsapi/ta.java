package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f78565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.k5 f78566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(l lVar, com.tencent.mm.plugin.appbrand.service.k5 k5Var) {
        super(0);
        this.f78565d = lVar;
        this.f78566e = k5Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.y lifecycleOwner = this.f78565d.getLifecycleOwner();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            final com.tencent.mm.plugin.appbrand.service.k5 k5Var = this.f78566e;
            lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.JsApiPredownloadMiniProgramPackage$invoke$preDownloadRequest$1$2$1
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroyed() {
                    k5Var.f83532f = null;
                }
            });
        }
        return oh5.f0.f319900a;
    }
}
