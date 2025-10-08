package a1;

/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f212a;

    /* renamed from: b, reason: collision with root package name */
    public final int f213b;

    public i(int i16, int i17) {
        this.f212a = i16;
        this.f213b = i17;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i17 >= i16)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f212a == iVar.f212a && this.f213b == iVar.f213b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f212a) * 31) + Integer.hashCode(this.f213b);
    }

    public String toString() {
        return "Interval(start=" + this.f212a + ", end=" + this.f213b + ')';
    }
}
