package w0;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0.o f387950e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(j1.u2 u2Var, y0.o oVar) {
        super(1);
        this.f387949d = u2Var;
        this.f387950e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new j0(this.f387949d, this.f387950e);
    }
}
