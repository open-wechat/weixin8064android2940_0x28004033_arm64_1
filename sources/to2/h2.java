package to2;

/* loaded from: classes2.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f366244a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f366245b;

    /* renamed from: c, reason: collision with root package name */
    public final float f366246c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f366247d = true;

    /* renamed from: e, reason: collision with root package name */
    public long f366248e;

    /* renamed from: f, reason: collision with root package name */
    public float f366249f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f366250g;

    public h2(long j16, boolean z16, float f16) {
        this.f366244a = j16;
        this.f366245b = z16;
        this.f366246c = f16;
        this.f366248e = j16;
        this.f366249f = f16;
        this.f366250g = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f366244a == h2Var.f366244a && this.f366245b == h2Var.f366245b && Float.compare(this.f366246c, h2Var.f366246c) == 0;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f366244a) * 31) + Boolean.hashCode(this.f366245b)) * 31) + Float.hashCode(this.f366246c);
    }

    public String toString() {
        return "StartStateCache(pos=" + this.f366244a + ", isPauseOnStart=" + this.f366245b + ", speedRatio=" + this.f366246c + ')';
    }
}
