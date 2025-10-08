package f1;

/* loaded from: classes12.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f225359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f225360e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f225361f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f225362g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(o2.w0 w0Var, x1 x1Var, o2.m1 m1Var, int i16) {
        super(1);
        this.f225359d = w0Var;
        this.f225360e = x1Var;
        this.f225361f = m1Var;
        this.f225362g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.w0 w0Var = this.f225359d;
        x1 x1Var = this.f225360e;
        int i16 = x1Var.f225373e;
        c3.r0 r0Var = x1Var.f225374f;
        d5 d5Var = (d5) x1Var.f225375g.invoke();
        w2.k1 k1Var = d5Var != null ? d5Var.f225005a : null;
        boolean z16 = this.f225359d.getLayoutDirection() == i3.s.Rtl;
        o2.m1 m1Var = this.f225361f;
        z1.g gVarA = r4.a(w0Var, i16, r0Var, k1Var, z16, m1Var.f316012d);
        x0.y1 y1Var = x0.y1.Horizontal;
        int i17 = m1Var.f316012d;
        int i18 = this.f225362g;
        u4 u4Var = x1Var.f225372d;
        u4Var.b(y1Var, gVarA, i18, i17);
        o2.l1.e(layout, this.f225361f, fi5.d.b(-u4Var.a()), 0, 0.0f, 4, null);
        return oh5.f0.f319900a;
    }
}
