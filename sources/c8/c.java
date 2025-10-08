package c8;

/* loaded from: classes15.dex */
public final class c implements u {

    /* renamed from: a, reason: collision with root package name */
    public final h9.o f20488a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20489b;

    /* renamed from: c, reason: collision with root package name */
    public final long f20490c;

    /* renamed from: d, reason: collision with root package name */
    public final long f20491d;

    /* renamed from: e, reason: collision with root package name */
    public final long f20492e;

    /* renamed from: f, reason: collision with root package name */
    public int f20493f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20494g;

    public c(h9.o oVar, int i16, int i17, long j16, long j17) {
        this.f20488a = oVar;
        this.f20489b = i16 * 1000;
        this.f20490c = i17 * 1000;
        this.f20491d = j16 * 1000;
        this.f20492e = j17 * 1000;
    }

    public final void a(boolean z16) {
        this.f20493f = 0;
        this.f20494g = false;
        if (z16) {
            h9.o oVar = this.f20488a;
            synchronized (oVar) {
                if (oVar.f259997a) {
                    synchronized (oVar) {
                        boolean z17 = oVar.f260000d > 0;
                        oVar.f260000d = 0;
                        if (z17) {
                            oVar.b();
                        }
                    }
                }
            }
        }
    }
}
