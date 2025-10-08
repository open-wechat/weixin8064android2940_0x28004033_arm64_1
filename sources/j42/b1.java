package j42;

/* loaded from: classes5.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f276610a;

    /* renamed from: b, reason: collision with root package name */
    public final int f276611b;

    public b1(int i16, int i17) {
        this.f276610a = i16;
        this.f276611b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f276610a == b1Var.f276610a && this.f276611b == b1Var.f276611b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f276610a) * 31) + Integer.hashCode(this.f276611b);
    }

    public String toString() {
        return "SmileySpanInfo(start=" + this.f276610a + ", count=" + this.f276611b + ')';
    }
}
