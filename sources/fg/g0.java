package fg;

/* loaded from: classes5.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f228811a;

    /* renamed from: b, reason: collision with root package name */
    public final long f228812b;

    /* renamed from: c, reason: collision with root package name */
    public final long f228813c;

    public g0(long j16, long j17, long j18) {
        this.f228811a = j16;
        this.f228812b = j17;
        this.f228813c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f228811a == g0Var.f228811a && this.f228812b == g0Var.f228812b && this.f228813c == g0Var.f228813c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f228811a) * 31) + Long.hashCode(this.f228812b)) * 31) + Long.hashCode(this.f228813c);
    }

    public String toString() {
        return "V8RawPointer(isolatePtr=" + this.f228811a + ", contextPtr=" + this.f228812b + ", uvLoopPtr=" + this.f228813c + ')';
    }
}
