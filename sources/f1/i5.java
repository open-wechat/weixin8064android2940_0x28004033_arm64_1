package f1;

/* loaded from: classes12.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f225090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j5 f225091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f225092f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f225093g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(o2.w0 w0Var, j5 j5Var, o2.m1 m1Var, int i16) {
        super(1);
        this.f225090d = w0Var;
        this.f225091e = j5Var;
        this.f225092f = m1Var;
        this.f225093g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.w0 w0Var = this.f225090d;
        j5 j5Var = this.f225091e;
        int i16 = j5Var.f225134e;
        c3.r0 r0Var = j5Var.f225135f;
        d5 d5Var = (d5) j5Var.f225136g.invoke();
        w2.k1 k1Var = d5Var != null ? d5Var.f225005a : null;
        o2.m1 m1Var = this.f225092f;
        z1.g gVarA = r4.a(w0Var, i16, r0Var, k1Var, false, m1Var.f316012d);
        x0.y1 y1Var = x0.y1.Vertical;
        int i17 = m1Var.f316013e;
        int i18 = this.f225093g;
        u4 u4Var = j5Var.f225133d;
        u4Var.b(y1Var, gVarA, i18, i17);
        o2.l1.e(layout, this.f225092f, 0, fi5.d.b(-u4Var.a()), 0.0f, 4, null);
        return oh5.f0.f319900a;
    }
}
