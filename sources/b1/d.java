package b1;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f10628a;

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f10628a == ((d) obj).f10628a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f10628a);
    }

    public String toString() {
        return "GridItemSpan(packedValue=" + this.f10628a + ')';
    }
}
