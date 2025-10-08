package w0;

/* loaded from: classes12.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0.o f387880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(j1.u2 u2Var, y0.o oVar) {
        super(1);
        this.f387879d = u2Var;
        this.f387880e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new e1(this.f387879d, this.f387880e);
    }
}
