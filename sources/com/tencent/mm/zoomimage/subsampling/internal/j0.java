package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f201593e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var, androidx.lifecycle.y yVar, boolean z16) {
        super(0);
        this.f201592d = m0Var;
        this.f201593e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201592d;
        sb6.append(m0Var.f201615a);
        sb6.append(". lifecycle. ");
        sb6.append(this.f201593e.getLifecycle().b());
        sb6.append(". disabledAutoStopWithLifecycle=false. '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
