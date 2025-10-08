package vj;

/* loaded from: classes11.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f383280a;

    /* renamed from: b, reason: collision with root package name */
    public final long f383281b;

    /* renamed from: c, reason: collision with root package name */
    public final long f383282c;

    public q(long j16, long j17, long j18, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 300000L : j16;
        j17 = (i16 & 2) != 0 ? 3000L : j17;
        j18 = (i16 & 4) != 0 ? 1000L : j18;
        this.f383280a = j16;
        this.f383281b = j17;
        this.f383282c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f383280a == qVar.f383280a && this.f383281b == qVar.f383281b && this.f383282c == qVar.f383282c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f383280a) * 31) + Long.hashCode(this.f383281b)) * 31) + Long.hashCode(this.f383282c);
    }

    public String toString() {
        return "DelayReleaseConfig(inactiveDelayMs=" + this.f383280a + ", backgroundDelayMs=" + this.f383281b + ", deepBackgroundDelayMs=" + this.f383282c + ')';
    }
}
