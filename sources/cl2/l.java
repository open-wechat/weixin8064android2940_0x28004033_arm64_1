package cl2;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f24706a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24707b;

    public l(long j16, long j17) {
        this.f24706a = j16;
        this.f24707b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f24706a == lVar.f24706a && this.f24707b == lVar.f24707b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f24706a) * 31) + Long.hashCode(this.f24707b);
    }

    public String toString() {
        return "CacheKey(feedId=" + this.f24706a + ", refCommentId=" + this.f24707b + ')';
    }
}
