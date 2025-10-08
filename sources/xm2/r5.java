package xm2;

/* loaded from: classes5.dex */
public final class r5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f425148a;

    /* renamed from: b, reason: collision with root package name */
    public final long f425149b;

    public r5(int i16, long j16) {
        this.f425148a = i16;
        this.f425149b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) obj;
        return this.f425148a == r5Var.f425148a && this.f425149b == r5Var.f425149b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f425148a) * 31) + Long.hashCode(this.f425149b);
    }

    public String toString() {
        return "StrategyPostProcessorHolder(strategy=" + this.f425148a + ", postProcessor=" + this.f425149b + ')';
    }
}
