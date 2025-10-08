package s65;

/* loaded from: classes6.dex */
public final class w5 {

    /* renamed from: a, reason: collision with root package name */
    public final double f352663a;

    /* renamed from: b, reason: collision with root package name */
    public final double f352664b;

    /* renamed from: c, reason: collision with root package name */
    public final int f352665c;

    public w5(double d16, double d17, int i16, int i17, kotlin.jvm.internal.i iVar) {
        d16 = (i17 & 1) != 0 ? 0.0d : d16;
        d17 = (i17 & 2) != 0 ? 0.0d : d17;
        i16 = (i17 & 4) != 0 ? 17 : i16;
        this.f352663a = d16;
        this.f352664b = d17;
        this.f352665c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5)) {
            return false;
        }
        w5 w5Var = (w5) obj;
        return Double.compare(this.f352663a, w5Var.f352663a) == 0 && Double.compare(this.f352664b, w5Var.f352664b) == 0 && this.f352665c == w5Var.f352665c;
    }

    public int hashCode() {
        return (((Double.hashCode(this.f352663a) * 31) + Double.hashCode(this.f352664b)) * 31) + Integer.hashCode(this.f352665c);
    }

    public String toString() {
        return "LayoutConfig(X_width=" + this.f352663a + ", X_height=" + this.f352664b + ", gravity=" + this.f352665c + ')';
    }
}
