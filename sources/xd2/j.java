package xd2;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f422670a;

    public j(long j16) {
        this.f422670a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f422670a == ((j) obj).f422670a;
    }

    public int hashCode() {
        return Long.hashCode(this.f422670a);
    }

    public String toString() {
        return "FinderLiveBalanceData(wecoinBalance=" + this.f422670a + ')';
    }
}
