package w0;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f387902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.r f387903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f387904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f387905g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f387906h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f387907i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f387908m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c2.n f387909n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z16, a2.r rVar, long j16, float f16, float f17, long j17, long j18, c2.n nVar) {
        super(1);
        this.f387902d = z16;
        this.f387903e = rVar;
        this.f387904f = j16;
        this.f387905g = f16;
        this.f387906h = f17;
        this.f387907i = j17;
        this.f387908m = j18;
        this.f387909n = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f onDrawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(onDrawWithContent, "$this$onDrawWithContent");
        q2.o0 o0Var = (q2.o0) onDrawWithContent;
        o0Var.b();
        if (this.f387902d) {
            c2.h.h(onDrawWithContent, this.f387903e, 0L, 0L, this.f387904f, 0.0f, null, null, 0, 246, null);
        } else {
            long j16 = this.f387904f;
            float fB = z1.a.b(j16);
            float f16 = this.f387905g;
            if (fB < f16) {
                float f17 = this.f387906h;
                float fD = z1.k.d(o0Var.a());
                float f18 = this.f387906h;
                float f19 = fD - f18;
                float fB2 = z1.k.b(o0Var.a()) - f18;
                a2.r rVar = this.f387903e;
                long j17 = this.f387904f;
                c2.b bVar = (c2.b) o0Var.u();
                long jB = bVar.b();
                bVar.a().c();
                ((c2.d) bVar.f19071a).a(f17, f17, f19, fB2, 0);
                c2.h.h(onDrawWithContent, rVar, 0L, 0L, j17, 0.0f, null, null, 0, 246, null);
                bVar.a().b();
                bVar.c(jB);
            } else {
                c2.h.h(onDrawWithContent, this.f387903e, this.f387907i, this.f387908m, j.c(j16, f16), 0.0f, this.f387909n, null, 0, 208, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
