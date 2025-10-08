package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va5.k f201570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m0 m0Var, va5.k kVar) {
        super(0);
        this.f201569d = m0Var;
        this.f201570e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201569d;
        sb6.append(m0Var.f201615a);
        sb6.append(". setImage. '");
        sb6.append(m0Var.f201629o);
        sb6.append("' -> '");
        sb6.append(this.f201570e);
        sb6.append('\'');
        return sb6.toString();
    }
}
