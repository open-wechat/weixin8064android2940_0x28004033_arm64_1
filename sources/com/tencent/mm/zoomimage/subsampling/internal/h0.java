package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f201581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(m0 m0Var, boolean z16) {
        super(0);
        this.f201580d = m0Var;
        this.f201581e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201580d;
        sb6.append(m0Var.f201615a);
        sb6.append(". stopped=");
        sb6.append(this.f201581e);
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
