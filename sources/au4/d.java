package au4;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final long f9364a;

    /* renamed from: b, reason: collision with root package name */
    public long f9365b;

    public d(long j16) {
        this.f9364a = j16;
    }

    @Override // au4.e
    public boolean a() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Long lValueOf = Long.valueOf(this.f9365b);
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            this.f9365b = jUptimeMillis;
            return true;
        }
        boolean z16 = jUptimeMillis - lValueOf.longValue() > this.f9364a;
        if (z16) {
            this.f9365b = jUptimeMillis;
        }
        return z16;
    }
}
