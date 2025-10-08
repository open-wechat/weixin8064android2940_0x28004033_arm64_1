package h1;

/* loaded from: classes12.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f257375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x2 f257376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f257377f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f257378g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Object obj, x2 x2Var, di5.l lVar, j1.u2 u2Var) {
        super(1);
        this.f257375d = obj;
        this.f257376e = x2Var;
        this.f257377f = lVar;
        this.f257378g = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        x2 x2Var = this.f257376e;
        if (!kotlin.jvm.internal.o.b(this.f257375d, x2Var.c())) {
            this.f257377f.invoke(x2Var.c());
            this.f257378g.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
        }
        return new b2();
    }
}
