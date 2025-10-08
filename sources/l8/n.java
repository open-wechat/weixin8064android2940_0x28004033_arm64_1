package l8;

/* loaded from: classes15.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final g f296518a = new g();

    /* renamed from: b, reason: collision with root package name */
    public g8.o f296519b;

    /* renamed from: c, reason: collision with root package name */
    public g8.g f296520c;

    /* renamed from: d, reason: collision with root package name */
    public i f296521d;

    /* renamed from: e, reason: collision with root package name */
    public long f296522e;

    /* renamed from: f, reason: collision with root package name */
    public long f296523f;

    /* renamed from: g, reason: collision with root package name */
    public long f296524g;

    /* renamed from: h, reason: collision with root package name */
    public int f296525h;

    /* renamed from: i, reason: collision with root package name */
    public int f296526i;

    /* renamed from: j, reason: collision with root package name */
    public l f296527j;

    /* renamed from: k, reason: collision with root package name */
    public long f296528k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f296529l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f296530m;

    public void a(long j16) {
        this.f296524g = j16;
    }

    public abstract long b(j9.p pVar);

    public abstract boolean c(j9.p pVar, long j16, l lVar);

    public void d(boolean z16) {
        if (z16) {
            this.f296527j = new l();
            this.f296523f = 0L;
            this.f296525h = 0;
        } else {
            this.f296525h = 1;
        }
        this.f296522e = -1L;
        this.f296524g = 0L;
    }
}
