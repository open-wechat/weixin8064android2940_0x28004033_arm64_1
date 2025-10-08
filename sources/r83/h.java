package r83;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f343378a;

    /* renamed from: b, reason: collision with root package name */
    public long f343379b;

    /* renamed from: c, reason: collision with root package name */
    public int f343380c;

    public h(int i16, long j16, int i17) {
        this.f343378a = i16;
        this.f343379b = j16;
        this.f343380c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f343378a == hVar.f343378a && this.f343379b == hVar.f343379b && this.f343380c == hVar.f343380c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f343378a) * 31) + Long.hashCode(this.f343379b)) * 31) + Integer.hashCode(this.f343380c);
    }

    public String toString() {
        return "CostInfo(idx=" + this.f343378a + ", totalCost=" + this.f343379b + ", times=" + this.f343380c + ')';
    }
}
