package eb5;

/* loaded from: classes14.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f220184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f220185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f220186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f220187g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f220188h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f220189i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ a1 f220190m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f220191n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f220192o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f220193p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f220194q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220195r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220196s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(float f16, float f17, float f18, long j16, long j17, long j18, a1 a1Var, long j19, float f19, long j26, float f26, wa5.v vVar, wa5.v vVar2) {
        super(0);
        this.f220184d = f16;
        this.f220185e = f17;
        this.f220186f = f18;
        this.f220187g = j16;
        this.f220188h = j17;
        this.f220189i = j18;
        this.f220190m = a1Var;
        this.f220191n = j19;
        this.f220192o = f19;
        this.f220193p = j26;
        this.f220194q = f26;
        this.f220195r = vVar;
        this.f220196s = vVar2;
    }

    @Override // di5.a
    public Object invoke() {
        float f16 = this.f220184d;
        float f17 = this.f220185e;
        float f18 = this.f220186f;
        long j16 = this.f220187g;
        long j17 = this.f220188h;
        long jD = wa5.l.d(j16, j17);
        long j18 = this.f220189i;
        return this.f220190m.f220152b + ". gestureTransform. centroid=" + wa5.m.e(this.f220191n) + ", zoomChange=" + wa5.b.c(this.f220192o, 4) + ", userScale=" + wa5.b.c(f17, 4) + " -> " + wa5.b.c(f16, 4) + '(' + wa5.b.c(f16 - f17, 4) + ") -> " + wa5.b.c(f18, 4) + '(' + wa5.b.c(f18 - f17, 4) + "), panChange=" + wa5.m.e(this.f220193p) + ", userOffset=" + wa5.m.e(j17) + " -> " + wa5.m.e(j16) + '(' + wa5.m.e(jD) + ") -> " + wa5.m.e(j18) + '(' + wa5.m.e(wa5.l.d(j18, j17)) + "), rotationChange=" + wa5.b.c(this.f220194q, 4) + ". userTransform=" + wa5.w.c(this.f220195r) + " -> " + wa5.w.c(this.f220196s);
    }
}
