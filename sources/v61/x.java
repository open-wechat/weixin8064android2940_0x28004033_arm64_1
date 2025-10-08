package v61;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final long f379287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f379288b;

    public x(long j16, int i16) {
        this.f379287a = j16;
        this.f379288b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f379287a == xVar.f379287a && this.f379288b == xVar.f379288b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f379287a) * 31) + Integer.hashCode(this.f379288b);
    }

    public String toString() {
        return "StartArgs(intervalMillis=" + this.f379287a + ", shortEdge=" + this.f379288b + ')';
    }
}
