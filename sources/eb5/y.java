package eb5;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f220372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f220373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a1 a1Var, long j16, long j17) {
        super(1);
        this.f220371d = a1Var;
        this.f220372e = j16;
        this.f220373f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((wa5.l) obj).f390253a;
        a1 a1Var = this.f220371d;
        wa5.v vVar = a1Var.f220170t;
        long jC = a1Var.c(j16, vVar.c());
        boolean z16 = !(jC == vVar.f390269b);
        if (z16) {
            wa5.v vVar2 = a1Var.f220170t;
            wa5.v vVarA = vVar2.a((28 & 1) != 0 ? vVar2.f390268a : 0L, (28 & 2) != 0 ? vVar2.f390269b : jC, (28 & 4) != 0 ? vVar2.f390270c : 0.0f, (28 & 8) != 0 ? vVar2.f390271d : 0L, (28 & 16) != 0 ? vVar2.f390272e : 0L);
            a1Var.f220151a.d(new x(a1Var, this.f220372e, this.f220373f, vVarA, z16));
            a1Var.j(vVarA);
        }
        return Boolean.valueOf(z16);
    }
}
