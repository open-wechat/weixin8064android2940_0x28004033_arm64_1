package to2;

/* loaded from: classes5.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366299a;

    /* renamed from: b, reason: collision with root package name */
    public long f366300b;

    /* renamed from: c, reason: collision with root package name */
    public long f366301c;

    /* renamed from: d, reason: collision with root package name */
    public long f366302d;

    public m2(int i16) {
        this.f366299a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m2) && this.f366299a == ((m2) obj).f366299a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f366299a);
    }

    public String toString() {
        return "LastPreloadTimeStampCache(liveTabId=" + this.f366299a + ')';
    }
}
