package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va5.n f201586e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var, va5.n nVar) {
        super(0);
        this.f201585d = m0Var;
        this.f201586e = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201585d;
        sb6.append(m0Var.f201615a);
        sb6.append(". tileAnimationSpec=");
        sb6.append(this.f201586e);
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
