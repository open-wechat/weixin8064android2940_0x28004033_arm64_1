package l52;

import android.os.SystemClock;

/* loaded from: classes13.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f295935a;

    /* renamed from: b, reason: collision with root package name */
    public long f295936b;

    /* renamed from: c, reason: collision with root package name */
    public long f295937c;

    public p0(long j16, long j17, long j18) {
        this.f295935a = j16;
        this.f295936b = j17;
        this.f295937c = j18;
    }

    public final long a() {
        long jB;
        long jElapsedRealtime;
        if (this.f295936b > 0) {
            jB = b();
            jElapsedRealtime = (this.f295937c + SystemClock.elapsedRealtime()) - this.f295936b;
        } else {
            jB = b();
            jElapsedRealtime = this.f295937c;
        }
        return jB - jElapsedRealtime;
    }

    public final long b() {
        return SystemClock.elapsedRealtime() - this.f295935a;
    }
}
