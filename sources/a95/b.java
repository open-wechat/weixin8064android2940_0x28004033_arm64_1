package a95;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f1835a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1836b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1837c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1838d;

    /* renamed from: e, reason: collision with root package name */
    public final double f1839e;

    public b(long j16, double d16, long j17, double d17, double d18) {
        this.f1835a = j16;
        this.f1836b = d16;
        this.f1837c = j17;
        this.f1838d = d17;
        this.f1839e = d18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1835a == bVar.f1835a && Double.compare(this.f1836b, bVar.f1836b) == 0 && this.f1837c == bVar.f1837c && Double.compare(this.f1838d, bVar.f1838d) == 0 && Double.compare(this.f1839e, bVar.f1839e) == 0;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f1835a) * 31) + Double.hashCode(this.f1836b)) * 31) + Long.hashCode(this.f1837c)) * 31) + Double.hashCode(this.f1838d)) * 31) + Double.hashCode(this.f1839e);
    }

    public String toString() {
        return "TextureInfo(texId=" + this.f1835a + ", ratio=" + this.f1836b + ", rotate=" + this.f1837c + ", width=" + this.f1838d + ", height=" + this.f1839e + ')';
    }
}
