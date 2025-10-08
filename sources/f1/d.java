package f1;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f224990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.g0 f224991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2.z f224992f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(float f16, a2.g0 g0Var, a2.z zVar) {
        super(1);
        this.f224990d = f16;
        this.f224991e = g0Var;
        this.f224992f = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f onDrawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(onDrawWithContent, "$this$onDrawWithContent");
        q2.o0 o0Var = (q2.o0) onDrawWithContent;
        o0Var.b();
        a2.g0 g0Var = this.f224991e;
        a2.z zVar = this.f224992f;
        c2.b bVar = (c2.b) o0Var.u();
        long jB = bVar.b();
        bVar.a().c();
        c2.d dVar = (c2.d) bVar.f19071a;
        dVar.d(this.f224990d, 0.0f);
        long j16 = z1.e.f441007b;
        a2.u uVarA = ((c2.b) dVar.f19077a).a();
        uVarA.g(z1.e.c(j16), z1.e.d(j16));
        uVarA.u(45.0f);
        uVarA.g(-z1.e.c(j16), -z1.e.d(j16));
        c2.h.d(onDrawWithContent, g0Var, 0L, 0.0f, null, zVar, 0, 46, null);
        bVar.a().b();
        bVar.c(jB);
        return oh5.f0.f319900a;
    }
}
