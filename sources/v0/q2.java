package v0;

/* loaded from: classes12.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f377596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e2 f377597e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(k2 k2Var, e2 e2Var) {
        super(1);
        this.f377596d = k2Var;
        this.f377597e = e2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        k2 k2Var = this.f377596d;
        k2Var.getClass();
        e2 animation = this.f377597e;
        kotlin.jvm.internal.o.g(animation, "animation");
        k2Var.f377499h.add(animation);
        return new p2(k2Var, animation);
    }
}
