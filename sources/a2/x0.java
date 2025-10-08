package a2;

/* loaded from: classes12.dex */
public final class x0 implements e0 {

    /* renamed from: d, reason: collision with root package name */
    public float f753d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f754e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f755f = 1.0f;

    /* renamed from: g, reason: collision with root package name */
    public float f756g;

    /* renamed from: h, reason: collision with root package name */
    public float f757h;

    /* renamed from: i, reason: collision with root package name */
    public float f758i;

    /* renamed from: m, reason: collision with root package name */
    public long f759m;

    /* renamed from: n, reason: collision with root package name */
    public long f760n;

    /* renamed from: o, reason: collision with root package name */
    public float f761o;

    /* renamed from: p, reason: collision with root package name */
    public float f762p;

    /* renamed from: q, reason: collision with root package name */
    public float f763q;

    /* renamed from: r, reason: collision with root package name */
    public float f764r;

    /* renamed from: s, reason: collision with root package name */
    public long f765s;

    /* renamed from: t, reason: collision with root package name */
    public a1 f766t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f767u;

    /* renamed from: v, reason: collision with root package name */
    public i3.f f768v;

    public x0() {
        long j16 = f0.f711a;
        this.f759m = j16;
        this.f760n = j16;
        this.f764r = 8.0f;
        this.f765s = i1.f730b;
        this.f766t = v0.f747a;
        this.f768v = new i3.g(1.0f, 1.0f);
    }

    @Override // i3.f
    public long A(long j16) {
        return i3.e.e(this, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return i3.e.f(this, f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return i3.e.a(this, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return i3.e.d(this, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * getDensity();
    }

    @Override // i3.f
    public long d(long j16) {
        return i3.e.c(this, j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f768v.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f768v.getFontScale();
    }

    @Override // i3.f
    public float r(int i16) {
        return i3.e.b(this, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }
}
