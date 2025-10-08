package v0;

import j1.p4;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f377653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f377654e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(v0 v0Var, p0 p0Var) {
        super(1);
        this.f377653d = v0Var;
        this.f377654e = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        v0 v0Var = this.f377653d;
        v0Var.getClass();
        p0 animation = this.f377654e;
        kotlin.jvm.internal.o.g(animation, "animation");
        v0Var.f377634a.b(animation);
        ((p4) v0Var.f377635b).setValue(Boolean.TRUE);
        return new x0(v0Var, animation);
    }
}
