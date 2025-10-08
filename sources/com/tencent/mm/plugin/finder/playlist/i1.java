package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f115421e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f115422f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(t1 t1Var, long j16, di5.l lVar) {
        super(0);
        this.f115420d = t1Var;
        this.f115421e = j16;
        this.f115422f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        t1 t1Var = this.f115420d;
        m0 m0Var = t1Var.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var.y();
        t1Var.o(this.f115421e, this.f115422f);
        return oh5.f0.f319900a;
    }
}
