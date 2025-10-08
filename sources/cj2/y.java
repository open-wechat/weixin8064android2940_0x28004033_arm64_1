package cj2;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final long f24198a;

    public y(long j16) {
        this.f24198a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f24198a == ((y) obj).f24198a;
    }

    public int hashCode() {
        return Long.hashCode(this.f24198a);
    }

    public String toString() {
        return "CacheTime(lastTime=" + this.f24198a + ')';
    }
}
