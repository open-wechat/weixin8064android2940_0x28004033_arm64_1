package j9;

import android.os.SystemClock;

/* loaded from: classes15.dex */
public final class y implements j {

    /* renamed from: d, reason: collision with root package name */
    public boolean f278641d;

    /* renamed from: e, reason: collision with root package name */
    public long f278642e;

    /* renamed from: f, reason: collision with root package name */
    public long f278643f;

    /* renamed from: g, reason: collision with root package name */
    public c8.y f278644g = c8.y.f20619d;

    @Override // j9.j
    public c8.y a(c8.y yVar) {
        if (this.f278641d) {
            b(e());
        }
        this.f278644g = yVar;
        return yVar;
    }

    public void b(long j16) {
        this.f278642e = j16;
        if (this.f278641d) {
            this.f278643f = SystemClock.elapsedRealtime();
        }
    }

    @Override // j9.j
    public c8.y d() {
        return this.f278644g;
    }

    @Override // j9.j
    public long e() {
        long j16 = this.f278642e;
        if (!this.f278641d) {
            return j16;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f278643f;
        return j16 + (this.f278644g.f20620a == 1.0f ? c8.b.a(jElapsedRealtime) : jElapsedRealtime * r4.f20622c);
    }
}
