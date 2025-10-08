package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public final class eb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fb f81510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(fb fbVar) {
        super(0);
        this.f81510d = fbVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = this.f81510d.f81526a.F();
        kotlin.jvm.internal.o.d(lVarF);
        com.tencent.mm.plugin.appbrand.appcache.a4 a4VarO = com.tencent.mm.plugin.appbrand.appcache.u9.o(((com.tencent.luggage.sdk.jsapi.component.b) lVarF).T1(), false);
        kotlin.jvm.internal.o.e(a4VarO, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.IWxaPkgRuntimeReader");
        return a4VarO;
    }
}
