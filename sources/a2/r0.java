package a2;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f744a;

    public boolean equals(Object obj) {
        if (obj instanceof r0) {
            return this.f744a == ((r0) obj).f744a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f744a);
    }

    public String toString() {
        int i16 = this.f744a;
        if (i16 == 0) {
            return "NonZero";
        }
        return i16 == 1 ? "EvenOdd" : "Unknown";
    }
}
