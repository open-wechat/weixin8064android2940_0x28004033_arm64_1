package x2;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f419468a;

    /* renamed from: b, reason: collision with root package name */
    public final int f419469b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f419470c;

    public b(int i16, int i17, boolean z16) {
        this.f419468a = i16;
        this.f419469b = i17;
        this.f419470c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f419468a == bVar.f419468a && this.f419469b == bVar.f419469b && this.f419470c == bVar.f419470c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f419468a) * 31) + Integer.hashCode(this.f419469b)) * 31;
        boolean z16 = this.f419470c;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return iHashCode + i16;
    }

    public String toString() {
        return "BidiRun(start=" + this.f419468a + ", end=" + this.f419469b + ", isRtl=" + this.f419470c + ')';
    }
}
