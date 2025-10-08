package v0;

/* loaded from: classes12.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f377524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f377525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(k2 k2Var, k2 k2Var2) {
        super(1);
        this.f377524d = k2Var;
        this.f377525e = k2Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        k2 k2Var = this.f377524d;
        k2Var.getClass();
        k2 transition = this.f377525e;
        kotlin.jvm.internal.o.g(transition, "transition");
        k2Var.f377500i.add(transition);
        return new l2(k2Var, transition);
    }
}
