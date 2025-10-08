package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes14.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f115434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(q2 q2Var) {
        super(0);
        this.f115434d = q2Var;
    }

    @Override // di5.a
    public Object invoke() {
        q2 q2Var = this.f115434d;
        t2 t2Var = q2Var.f115500c;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var.f();
        q2Var.b();
        return oh5.f0.f319900a;
    }
}
