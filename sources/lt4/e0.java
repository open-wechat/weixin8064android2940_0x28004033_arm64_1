package lt4;

/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f300477a;

    /* renamed from: b, reason: collision with root package name */
    public final int f300478b;

    public e0(int i16, int i17) {
        this.f300477a = i16;
        this.f300478b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f300477a == e0Var.f300477a && this.f300478b == e0Var.f300478b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f300477a) * 31) + Integer.hashCode(this.f300478b);
    }

    public String toString() {
        return "Limit(limit=" + this.f300477a + ", offset=" + this.f300478b + ')';
    }
}
