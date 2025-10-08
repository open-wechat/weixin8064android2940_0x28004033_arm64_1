package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

/* loaded from: classes8.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x f80753d;

    /* renamed from: e */
    public final /* synthetic */ String f80754e;

    /* renamed from: f */
    public final /* synthetic */ String f80755f;

    /* renamed from: g */
    public final /* synthetic */ l0 f80756g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(x xVar, String str, String str2, l0 l0Var) {
        super(0);
        this.f80753d = xVar;
        this.f80754e = str;
        this.f80755f = str2;
        this.f80756g = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f80753d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandComponentImpl");
        int i16 = this.f80756g.f80760c;
        return ((com.tencent.mm.plugin.appbrand.jsapi.m) obj).P(this.f80754e, this.f80755f, "", i16);
    }
}
