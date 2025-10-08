package h1;

/* loaded from: classes12.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f257453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f257454f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f257455g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f257456h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257457i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257458m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257459n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257460o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ j4 f257461p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f257462q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f257463r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f257464s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(o2.m1 m1Var, int i16, int i17, int i18, int i19, o2.m1 m1Var2, o2.m1 m1Var3, o2.m1 m1Var4, o2.m1 m1Var5, j4 j4Var, int i26, int i27, o2.w0 w0Var) {
        super(1);
        this.f257452d = m1Var;
        this.f257453e = i16;
        this.f257454f = i17;
        this.f257455g = i18;
        this.f257456h = i19;
        this.f257457i = m1Var2;
        this.f257458m = m1Var3;
        this.f257459n = m1Var4;
        this.f257460o = m1Var5;
        this.f257461p = j4Var;
        this.f257462q = i26;
        this.f257463r = i27;
        this.f257464s = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        int iB;
        int iB2;
        boolean z17;
        o2.m1 m1Var;
        o2.m1 m1Var2;
        j4 j4Var;
        int i16;
        o2.m1 m1Var3;
        int iB3;
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.w0 w0Var = this.f257464s;
        o2.m1 m1Var4 = this.f257460o;
        o2.m1 m1Var5 = this.f257459n;
        o2.m1 m1Var6 = this.f257458m;
        int i17 = this.f257456h;
        int i18 = this.f257455g;
        j4 j4Var2 = this.f257461p;
        o2.m1 m1Var7 = this.f257452d;
        if (m1Var7 != null) {
            int i19 = this.f257453e - this.f257454f;
            if (i19 < 0) {
                i19 = 0;
            }
            int i26 = i19;
            o2.m1 m1Var8 = this.f257457i;
            boolean z18 = j4Var2.f257530a;
            int i27 = this.f257463r + this.f257462q;
            float density = w0Var.getDensity();
            float f16 = d4.f257398a;
            if (m1Var5 != null) {
                int i28 = v1.d.f377760a;
                z17 = z18;
                m1Var = m1Var8;
                m1Var2 = m1Var7;
                j4Var = j4Var2;
                i16 = i18;
                o2.l1.e(layout, m1Var5, 0, fi5.d.b(((i17 - m1Var5.f316013e) / 2.0f) * (1 + 0.0f)), 0.0f, 4, null);
            } else {
                z17 = z18;
                m1Var = m1Var8;
                m1Var2 = m1Var7;
                j4Var = j4Var2;
                i16 = i18;
            }
            if (m1Var4 != null) {
                int i29 = i16 - m1Var4.f316012d;
                int i36 = v1.d.f377760a;
                o2.l1.e(layout, m1Var4, i29, fi5.d.b(((i17 - m1Var4.f316013e) / 2.0f) * (1 + 0.0f)), 0.0f, 4, null);
            }
            if (z17) {
                int i37 = v1.d.f377760a;
                m1Var3 = m1Var2;
                iB3 = fi5.d.b(((i17 - m1Var3.f316013e) / 2.0f) * (1 + 0.0f));
            } else {
                m1Var3 = m1Var2;
                iB3 = fi5.d.b(b4.f257370b * density);
            }
            o2.l1.e(layout, m1Var3, b4.e(m1Var5), iB3 - fi5.d.b((iB3 - i26) * j4Var.f257531b), 0.0f, 4, null);
            o2.l1.e(layout, m1Var, b4.e(m1Var5), i27, 0.0f, 4, null);
            if (m1Var6 != null) {
                o2.l1.e(layout, m1Var6, b4.e(m1Var5), i27, 0.0f, 4, null);
            }
        } else {
            o2.m1 m1Var9 = this.f257457i;
            boolean z19 = j4Var2.f257530a;
            float density2 = w0Var.getDensity();
            float f17 = d4.f257398a;
            int iB4 = fi5.d.b(((z0.e2) j4Var2.f257532c).f440772b * density2);
            if (m1Var5 != null) {
                int i38 = v1.d.f377760a;
                z16 = z19;
                o2.l1.e(layout, m1Var5, 0, fi5.d.b(((i17 - m1Var5.f316013e) / 2.0f) * (1 + 0.0f)), 0.0f, 4, null);
            } else {
                z16 = z19;
            }
            if (m1Var4 != null) {
                int i39 = i18 - m1Var4.f316012d;
                int i46 = v1.d.f377760a;
                o2.l1.e(layout, m1Var4, i39, fi5.d.b(((i17 - m1Var4.f316013e) / 2.0f) * (1 + 0.0f)), 0.0f, 4, null);
            }
            if (z16) {
                int i47 = v1.d.f377760a;
                iB = fi5.d.b(((i17 - m1Var9.f316013e) / 2.0f) * (1 + 0.0f));
            } else {
                iB = iB4;
            }
            o2.l1.e(layout, m1Var9, b4.e(m1Var5), iB, 0.0f, 4, null);
            if (m1Var6 != null) {
                if (z16) {
                    int i48 = v1.d.f377760a;
                    iB2 = fi5.d.b(((i17 - m1Var6.f316013e) / 2.0f) * (1 + 0.0f));
                } else {
                    iB2 = iB4;
                }
                o2.l1.e(layout, m1Var6, b4.e(m1Var5), iB2, 0.0f, 4, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
