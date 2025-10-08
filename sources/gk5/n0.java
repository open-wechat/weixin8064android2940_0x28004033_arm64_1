package gk5;

/* loaded from: classes14.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f247997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nj5.u0 f247998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ik5.n0 f247999f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(s0 s0Var, nj5.u0 u0Var, ik5.n0 n0Var) {
        super(0);
        this.f247997d = s0Var;
        this.f247998e = u0Var;
        this.f247999f = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0Var = this.f247997d;
        x0 x0VarA = s0Var.a(s0Var.f248038a.f248042c);
        kotlin.jvm.internal.o.d(x0VarA);
        d dVar = s0Var.f248038a.f248040a.f248012e;
        kk5.o0 returnType = this.f247999f.getReturnType();
        kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
        return (yj5.g) dVar.c(x0VarA, this.f247998e, returnType);
    }
}
