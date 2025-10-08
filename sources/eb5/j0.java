package eb5;

/* loaded from: classes14.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f220236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f220237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f220238f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f220239g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f220240h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f220241i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a1 f220242m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f220243n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f220244o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f220245p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f220246q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220247r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220248s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(float f16, float f17, float f18, long j16, long j17, long j18, a1 a1Var, float f19, long j19, boolean z16, long j26, wa5.v vVar, wa5.v vVar2) {
        super(0);
        this.f220236d = f16;
        this.f220237e = f17;
        this.f220238f = f18;
        this.f220239g = j16;
        this.f220240h = j17;
        this.f220241i = j18;
        this.f220242m = a1Var;
        this.f220243n = f19;
        this.f220244o = j19;
        this.f220245p = z16;
        this.f220246q = j26;
        this.f220247r = vVar;
        this.f220248s = vVar2;
    }

    @Override // di5.a
    public Object invoke() {
        float f16 = this.f220236d;
        float f17 = this.f220237e;
        float f18 = f16 - f17;
        float f19 = this.f220238f - f17;
        long j16 = this.f220239g;
        long j17 = this.f220240h;
        return this.f220242m.f220152b + ". scale. targetScale=" + wa5.b.c(this.f220243n, 4) + ", centroidContentPoint=" + wa5.m.e(this.f220244o) + ", animated=" + this.f220245p + ". touchPoint=" + wa5.m.e(this.f220246q) + ", targetUserScale=" + wa5.b.c(f16, 4) + ", addUserScale=" + wa5.b.c(f18, 4) + " -> " + wa5.b.c(f19, 4) + ", addUserOffset=" + wa5.m.e(wa5.l.d(j16, j17)) + " -> " + wa5.m.e(wa5.l.d(this.f220241i, j17)) + ", userTransform=" + wa5.w.c(this.f220247r) + " -> " + wa5.w.c(this.f220248s);
    }
}
