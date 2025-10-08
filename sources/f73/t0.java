package f73;

/* loaded from: classes5.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public long f226557a;

    /* renamed from: b, reason: collision with root package name */
    public int f226558b;

    public t0(long j16, int i16) {
        this.f226557a = j16;
        this.f226558b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f226557a == t0Var.f226557a && this.f226558b == t0Var.f226558b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f226557a) * 31) + Integer.hashCode(this.f226558b);
    }

    public String toString() {
        return "LoadParams(loadSize=" + this.f226557a + ", loadPercent=" + this.f226558b + ')';
    }
}
