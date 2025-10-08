package com.tencent.mm.plugin.appbrand.jsapi.pay;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f77779d;

    /* renamed from: e */
    public final /* synthetic */ r0 f77780e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77781f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(String str, r0 r0Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        super(1);
        this.f77779d = str;
        this.f77780e = r0Var;
        this.f77781f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        String str = this.f77779d;
        r0 r0Var = this.f77780e;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77781f;
        m0 m0Var = new m0(str, r0Var, c0Var);
        lifecycle.f279561g = m0Var;
        lifecycle.c(new n0(str, r0Var, c0Var));
        lifecycle.b(new o0(c0Var, str, r0Var));
        return oh5.f0.f319900a;
    }
}
