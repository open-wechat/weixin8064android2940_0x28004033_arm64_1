package xd2;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f422668a;

    /* renamed from: b, reason: collision with root package name */
    public final long f422669b;

    public i0(boolean z16, long j16) {
        this.f422668a = z16;
        this.f422669b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f422668a == i0Var.f422668a && this.f422669b == i0Var.f422669b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f422668a) * 31) + Long.hashCode(this.f422669b);
    }

    public String toString() {
        return "NextConfig(continuePolling=" + this.f422668a + ", delayTimeMs=" + this.f422669b + ')';
    }
}
