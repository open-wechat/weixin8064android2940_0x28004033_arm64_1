package xa3;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f421889a;

    /* renamed from: b, reason: collision with root package name */
    public final String f421890b;

    public f(long j16, String nonceId) {
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f421889a = j16;
        this.f421890b = nonceId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f421889a == fVar.f421889a && kotlin.jvm.internal.o.b(this.f421890b, fVar.f421890b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f421889a) * 31) + this.f421890b.hashCode();
    }

    public String toString() {
        return "FinderFeedDetailCacheKey(feedId=" + this.f421889a + ", nonceId=" + this.f421890b + ')';
    }
}
