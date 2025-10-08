package fn2;

/* loaded from: classes12.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f231977a;

    /* renamed from: b, reason: collision with root package name */
    public final long f231978b;

    /* renamed from: c, reason: collision with root package name */
    public final float f231979c;

    /* renamed from: d, reason: collision with root package name */
    public final float f231980d;

    public b0(long j16, long j17, float f16, float f17) {
        this.f231977a = j16;
        this.f231978b = j17;
        this.f231979c = f16;
        this.f231980d = f17;
    }

    public final float a() {
        return this.f231979c;
    }

    public final long b() {
        return this.f231978b;
    }

    public final long c() {
        return this.f231977a;
    }

    public final float d() {
        return this.f231980d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f231977a == b0Var.f231977a && this.f231978b == b0Var.f231978b && Float.compare(this.f231979c, b0Var.f231979c) == 0 && Float.compare(this.f231980d, b0Var.f231980d) == 0;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f231977a) * 31) + Long.hashCode(this.f231978b)) * 31) + Float.hashCode(this.f231979c)) * 31) + Float.hashCode(this.f231980d);
    }

    public String toString() {
        return "BufferDurationStats(min=" + this.f231977a + ", max=" + this.f231978b + ", avg=" + this.f231979c + ", variance=" + this.f231980d + ')';
    }
}
