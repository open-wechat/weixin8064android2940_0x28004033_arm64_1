package p42;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f324205a;

    /* renamed from: b, reason: collision with root package name */
    public final int f324206b;

    public a(int i16, int i17) {
        this.f324205a = i16;
        this.f324206b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f324205a == aVar.f324205a && this.f324206b == aVar.f324206b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f324205a) * 31) + Integer.hashCode(this.f324206b);
    }

    public String toString() {
        return "CapsuleMarginInfo(leftMargin=" + this.f324205a + ", rightMargin=" + this.f324206b + ')';
    }
}
