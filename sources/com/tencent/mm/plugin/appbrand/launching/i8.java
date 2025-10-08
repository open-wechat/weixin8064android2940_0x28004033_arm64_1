package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79798d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(n8 n8Var) {
        super(1);
        this.f79798d = n8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m6 it = (m6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        n8 n8Var = this.f79798d;
        if (!n8Var.f79945r) {
            ((ib) n8Var).f79806t.k();
            n8Var.f79945r = true;
        }
        return oh5.f0.f319900a;
    }
}
