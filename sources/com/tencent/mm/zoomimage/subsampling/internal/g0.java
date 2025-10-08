package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f201574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f201575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i16, m0 m0Var) {
        super(0);
        this.f201574d = i16;
        this.f201575e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        db5.s.f209884a.getClass();
        String strE0 = ph5.n0.e0(vk5.d0.v(vk5.d0.n(vk5.d0.h(ph5.n0.H(db5.r.f209883b), new db5.p(this.f201574d)), db5.q.f209881d)), null, "[", "]", 0, null, null, 57, null);
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201575e;
        sb6.append(m0Var.f201615a);
        sb6.append(". pausedContinuousTransformTypes=");
        sb6.append(strE0);
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
