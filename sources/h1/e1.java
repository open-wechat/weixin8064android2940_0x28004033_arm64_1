package h1;

/* loaded from: classes12.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f257403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f257404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257405f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257406g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257407h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257408i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257409m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257410n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h1 f257411o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f257412p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(int i16, int i17, o2.m1 m1Var, o2.m1 m1Var2, o2.m1 m1Var3, o2.m1 m1Var4, o2.m1 m1Var5, o2.m1 m1Var6, h1 h1Var, o2.w0 w0Var) {
        super(1);
        this.f257403d = i16;
        this.f257404e = i17;
        this.f257405f = m1Var;
        this.f257406g = m1Var2;
        this.f257407h = m1Var3;
        this.f257408i = m1Var4;
        this.f257409m = m1Var5;
        this.f257410n = m1Var6;
        this.f257411o = h1Var;
        this.f257412p = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.m1 m1Var;
        int i16;
        int i17;
        int i18;
        int iB;
        int iB2;
        int iB3;
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.m1 m1Var2 = this.f257407h;
        o2.m1 m1Var3 = this.f257410n;
        h1 h1Var = this.f257411o;
        float f16 = h1Var.f257473c;
        o2.w0 w0Var = this.f257412p;
        float density = w0Var.getDensity();
        i3.s layoutDirection = w0Var.getLayoutDirection();
        float f17 = b1.f257359a;
        z0.d2 d2Var = h1Var.f257474d;
        int iB4 = fi5.d.b(((z0.e2) d2Var).f440772b * density);
        int iB5 = fi5.d.b(z0.a2.d(d2Var, layoutDirection) * density);
        float f18 = b4.f257371c * density;
        int i19 = this.f257403d;
        o2.m1 m1Var4 = this.f257405f;
        if (m1Var4 != null) {
            int i26 = v1.d.f377760a;
            m1Var = m1Var4;
            i16 = i19;
            i17 = iB4;
            i18 = 1;
            o2.l1.e(layout, m1Var4, 0, fi5.d.b(((i19 - m1Var4.f316013e) / 2.0f) * (1 + 0.0f)), 0.0f, 4, null);
        } else {
            m1Var = m1Var4;
            i16 = i19;
            i17 = iB4;
            i18 = 1;
        }
        o2.m1 m1Var5 = this.f257406g;
        if (m1Var5 != null) {
            int i27 = this.f257404e - m1Var5.f316012d;
            int i28 = v1.d.f377760a;
            o2.l1.e(layout, m1Var5, i27, fi5.d.b(((i16 - m1Var5.f316013e) / 2.0f) * (i18 + 0.0f)), 0.0f, 4, null);
        }
        boolean z16 = h1Var.f257472b;
        o2.m1 m1Var6 = this.f257408i;
        if (m1Var6 != null) {
            if (z16) {
                int i29 = v1.d.f377760a;
                iB3 = fi5.d.b(((i16 - m1Var6.f316013e) / 2.0f) * (i18 + 0.0f));
            } else {
                iB3 = i17;
            }
            float f19 = i18 - f16;
            o2.l1.e(layout, m1Var6, fi5.d.b(m1Var == null ? 0.0f : f19 * (b4.e(m1Var) - f18)) + iB5, fi5.d.b((iB3 * f19) - ((m1Var6.f316013e / 2) * f16)), 0.0f, 4, null);
        }
        if (z16) {
            int i36 = v1.d.f377760a;
            iB = fi5.d.b(((i16 - m1Var2.f316013e) / 2.0f) * (i18 + 0.0f));
        } else {
            iB = i17;
        }
        o2.l1.e(layout, m1Var2, b4.e(m1Var), iB, 0.0f, 4, null);
        o2.m1 m1Var7 = this.f257409m;
        if (m1Var7 != null) {
            if (z16) {
                int i37 = v1.d.f377760a;
                iB2 = fi5.d.b(((i16 - m1Var7.f316013e) / 2.0f) * (i18 + 0.0f));
            } else {
                iB2 = i17;
            }
            o2.l1.e(layout, m1Var7, b4.e(m1Var), iB2, 0.0f, 4, null);
        }
        o2.l1.d(layout, m1Var3, i3.m.f266505b, 0.0f, 2, null);
        return oh5.f0.f319900a;
    }
}
