package h9;

import android.os.SystemClock;

/* loaded from: classes15.dex */
public final class p implements e, m0 {

    /* renamed from: a, reason: collision with root package name */
    public final j9.x f260004a;

    /* renamed from: b, reason: collision with root package name */
    public final j9.d f260005b;

    /* renamed from: c, reason: collision with root package name */
    public int f260006c;

    /* renamed from: d, reason: collision with root package name */
    public long f260007d;

    /* renamed from: e, reason: collision with root package name */
    public long f260008e;

    /* renamed from: f, reason: collision with root package name */
    public long f260009f;

    /* renamed from: g, reason: collision with root package name */
    public long f260010g;

    /* renamed from: h, reason: collision with root package name */
    public long f260011h;

    public p() {
        j9.d dVar = j9.d.f278578a;
        this.f260004a = new j9.x(2000);
        this.f260005b = dVar;
        this.f260011h = -1L;
    }

    @Override // h9.m0
    public synchronized void a(Object obj, int i16) {
        this.f260008e += i16;
    }

    @Override // h9.m0
    public synchronized void b(Object obj) {
        j9.a.d(this.f260006c > 0);
        ((j9.z) this.f260005b).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i16 = (int) (jElapsedRealtime - this.f260007d);
        this.f260009f += i16;
        long j16 = this.f260010g;
        long j17 = this.f260008e;
        this.f260010g = j16 + j17;
        if (i16 > 0) {
            this.f260004a.a((int) Math.sqrt(j17), (8000 * j17) / r5);
            if (this.f260009f >= 2000 || this.f260010g >= 524288) {
                float fB = this.f260004a.b(0.5f);
                this.f260011h = Float.isNaN(fB) ? -1L : (long) fB;
            }
        }
        int i17 = this.f260006c - 1;
        this.f260006c = i17;
        if (i17 > 0) {
            this.f260007d = jElapsedRealtime;
        }
        this.f260008e = 0L;
    }

    @Override // h9.e
    public synchronized long c() {
        return this.f260011h;
    }

    @Override // h9.m0
    public synchronized void d(Object obj, n nVar) {
        if (this.f260006c == 0) {
            ((j9.z) this.f260005b).getClass();
            this.f260007d = SystemClock.elapsedRealtime();
        }
        this.f260006c++;
    }
}
