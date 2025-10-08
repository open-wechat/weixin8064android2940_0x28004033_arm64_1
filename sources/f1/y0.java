package f1;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f225380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f225381f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225382g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c3.v f225383h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c5 c5Var, y1.d0 d0Var, boolean z16, g1.y0 y0Var, c3.v vVar) {
        super(1);
        this.f225379d = c5Var;
        this.f225380e = d0Var;
        this.f225381f = z16;
        this.f225382g = y0Var;
        this.f225383h = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((z1.e) obj).f441011a;
        boolean z16 = !this.f225381f;
        c5 c5Var = this.f225379d;
        p1.e(c5Var, this.f225380e, z16);
        if (c5Var.b()) {
            if (c5Var.a() != v1.Selection) {
                d5 d5Var = c5Var.f224979g;
                if (d5Var != null) {
                    di5.l onValueChange = c5Var.f224987o;
                    c3.e editProcessor = c5Var.f224975c;
                    kotlin.jvm.internal.o.g(editProcessor, "editProcessor");
                    c3.v offsetMapping = this.f225383h;
                    kotlin.jvm.internal.o.g(offsetMapping, "offsetMapping");
                    kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
                    int iB = d5Var.b(j16, true);
                    ((a5) onValueChange).invoke(c3.e0.a(editProcessor.f19280a, null, w2.n1.a(iB, iB), null, 5, null));
                    if (c5Var.f224973a.f225143a.length() > 0) {
                        ((j1.p4) c5Var.f224980h).setValue(v1.Cursor);
                    }
                }
            } else {
                this.f225382g.g(new z1.e(j16));
            }
        }
        return oh5.f0.f319900a;
    }
}
