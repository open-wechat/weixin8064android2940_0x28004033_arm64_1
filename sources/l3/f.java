package l3;

import j1.a2;

/* loaded from: classes12.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f295419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f295420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b0 b0Var, f0 f0Var) {
        super(1);
        this.f295419d = b0Var;
        this.f295420e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        b0 b0Var = this.f295419d;
        b0Var.setPositionProvider(this.f295420e);
        b0Var.o();
        return new e();
    }
}
