package ji5;

/* loaded from: classes10.dex */
public final class n extends l implements h {

    /* renamed from: g, reason: collision with root package name */
    public static final n f280357g = new n(1, 0);

    public n(long j16, long j17) {
        super(j16, j17, 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ji5.h
    public boolean e(Comparable comparable) {
        long jLongValue = ((Number) comparable).longValue();
        return this.f280350d <= jLongValue && jLongValue <= this.f280351e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            if (!isEmpty() || !((n) obj).isEmpty()) {
                n nVar = (n) obj;
                if (this.f280350d == nVar.f280350d) {
                    if (this.f280351e == nVar.f280351e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ji5.h
    public Comparable g() {
        return Long.valueOf(this.f280351e);
    }

    @Override // ji5.h
    public Comparable h() {
        return Long.valueOf(this.f280350d);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j16 = this.f280350d;
        long j17 = 31 * (j16 ^ (j16 >>> 32));
        long j18 = this.f280351e;
        return (int) (j17 + (j18 ^ (j18 >>> 32)));
    }

    @Override // ji5.h
    public boolean isEmpty() {
        return this.f280350d > this.f280351e;
    }

    public String toString() {
        return this.f280350d + ".." + this.f280351e;
    }
}
