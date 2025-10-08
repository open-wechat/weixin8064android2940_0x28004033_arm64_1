package to2;

/* loaded from: classes2.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f366234a;

    /* renamed from: b, reason: collision with root package name */
    public final float f366235b;

    public g2(long j16, float f16) {
        this.f366234a = j16;
        this.f366235b = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f366234a == g2Var.f366234a && Float.compare(this.f366235b, g2Var.f366235b) == 0;
    }

    public int hashCode() {
        return (Long.hashCode(this.f366234a) * 31) + Float.hashCode(this.f366235b);
    }

    public String toString() {
        return "ImageFeedCache(feedId=" + this.f366234a + ", speedRatio=" + this.f366235b + ')';
    }
}
