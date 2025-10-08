package h1;

/* loaded from: classes12.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f257330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0.d2 f257331e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(long j16, z0.d2 d2Var) {
        super(1);
        this.f257330d = j16;
        this.f257331e = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.f drawWithContent = (c2.f) obj;
        kotlin.jvm.internal.o.g(drawWithContent, "$this$drawWithContent");
        long j16 = this.f257330d;
        float fD = z1.k.d(j16);
        if (fD > 0.0f) {
            q2.o0 o0Var = (q2.o0) drawWithContent;
            float fQ = o0Var.Q(b1.f257359a);
            float fQ2 = o0Var.Q(((z0.e2) this.f257331e).a(o0Var.getLayoutDirection())) - fQ;
            float f16 = 2;
            float fD2 = fD + fQ2 + (fQ * f16);
            i3.s layoutDirection = o0Var.getLayoutDirection();
            int[] iArr = z0.f257946a;
            float fD3 = iArr[layoutDirection.ordinal()] == 1 ? z1.k.d(o0Var.a()) - fD2 : fQ2 < 0.0f ? 0.0f : fQ2;
            if (iArr[o0Var.getLayoutDirection().ordinal()] == 1) {
                fD2 = z1.k.d(o0Var.a()) - (fQ2 >= 0.0f ? fQ2 : 0.0f);
            }
            float fB = z1.k.b(j16);
            float f17 = (-fB) / f16;
            float f18 = fB / f16;
            c2.b bVar = (c2.b) o0Var.u();
            long jB = bVar.b();
            bVar.a().c();
            ((c2.d) bVar.f19071a).a(fD3, f17, fD2, f18, 0);
            o0Var.b();
            bVar.a().b();
            bVar.c(jB);
        } else {
            ((q2.o0) drawWithContent).b();
        }
        return oh5.f0.f319900a;
    }
}
