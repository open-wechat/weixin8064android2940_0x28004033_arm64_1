package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w1 f79632d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79633e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(w1 w1Var, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        super(1);
        this.f79632d = w1Var;
        this.f79633e = k6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        lifecycle.c(new a2(this.f79632d, this.f79633e));
        return oh5.f0.f319900a;
    }
}
