package ac2;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f2369a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2370b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2371c;

    public d(int i16, long j16, float f16) {
        this.f2369a = i16;
        this.f2370b = j16;
        this.f2371c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2369a == dVar.f2369a && this.f2370b == dVar.f2370b && Float.compare(this.f2371c, dVar.f2371c) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f2369a) * 31) + Long.hashCode(this.f2370b)) * 31) + Float.hashCode(this.f2371c);
    }

    public String toString() {
        return "FirstTimeBeforeData(getOperatorCount=" + this.f2369a + ", liveId=" + this.f2370b + ", pss=" + this.f2371c + ')';
    }
}
