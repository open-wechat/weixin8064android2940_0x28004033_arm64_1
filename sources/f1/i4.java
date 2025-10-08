package f1;

/* loaded from: classes12.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0.o f225089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(j1.u2 u2Var, y0.o oVar) {
        super(1);
        this.f225088d = u2Var;
        this.f225089e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new h4(this.f225088d, this.f225089e);
    }
}
