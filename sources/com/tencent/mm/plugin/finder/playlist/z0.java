package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f115597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f115598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(t1 t1Var, Long l16, di5.l lVar) {
        super(0);
        this.f115596d = t1Var;
        this.f115597e = l16;
        this.f115598f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        t1 t1Var = this.f115596d;
        m0 m0Var = t1Var.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var.y();
        t1Var.n(this.f115597e, this.f115598f);
        return oh5.f0.f319900a;
    }
}
