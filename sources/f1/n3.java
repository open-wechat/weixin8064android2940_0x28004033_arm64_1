package f1;

/* loaded from: classes12.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0.d f225198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3.v f225199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225200f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f225201g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a2.r f225202h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(v0.d dVar, c3.v vVar, c3.e0 e0Var, c5 c5Var, a2.r rVar) {
        super(1);
        this.f225198d = dVar;
        this.f225199e = vVar;
        this.f225200f = e0Var;
        this.f225201g = c5Var;
        this.f225202h = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w2.k1 k1Var;
        c2.f drawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(drawWithContent, "$this$drawWithContent");
        q2.o0 o0Var = (q2.o0) drawWithContent;
        o0Var.b();
        float fE = ji5.p.e(((Number) this.f225198d.c()).floatValue(), 0.0f, 1.0f);
        if (!(fE == 0.0f)) {
            long j16 = this.f225200f.f19283b;
            int i16 = w2.m1.f388579c;
            int i17 = (int) (j16 >> 32);
            ((c3.t) this.f225199e).getClass();
            d5 d5Var = this.f225201g.f224979g;
            z1.g gVar = (d5Var == null || (k1Var = d5Var.f225005a) == null) ? new z1.g(0.0f, 0.0f, 0.0f, 0.0f) : k1Var.c(i17);
            float fQ = o0Var.Q(q3.f225257a);
            float f16 = fQ / 2;
            float f17 = gVar.f441013a + f16;
            float fD = z1.k.d(o0Var.a()) - f16;
            if (f17 > fD) {
                f17 = fD;
            }
            long jA = z1.f.a(f17, gVar.f441014b);
            long jA2 = z1.f.a(f17, gVar.f441016d);
            a2.r rVar = this.f225202h;
            int i18 = c2.i.f19079i0;
            o0Var.c(rVar, jA, jA2, fQ, 0, null, fE, null, 3);
        }
        return oh5.f0.f319900a;
    }
}
