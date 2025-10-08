package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f201598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, long j16) {
        super(0);
        this.f201597d = m0Var;
        this.f201598e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201597d;
        sb6.append(m0Var.f201615a);
        sb6.append(". contentSize=");
        sb6.append((Object) wa5.g.c(this.f201598e));
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
