package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(t1 t1Var) {
        super(0);
        this.f115361d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        t1 t1Var = this.f115361d;
        m0 m0Var = t1Var.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var.y();
        t1Var.n(null, null);
        return oh5.f0.f319900a;
    }
}
