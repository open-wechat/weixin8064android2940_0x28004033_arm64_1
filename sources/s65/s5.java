package s65;

/* loaded from: classes6.dex */
public final class s5 {

    /* renamed from: a, reason: collision with root package name */
    public final double f352629a;

    /* renamed from: b, reason: collision with root package name */
    public final double f352630b;

    /* renamed from: c, reason: collision with root package name */
    public final int f352631c;

    public s5(double d16, double d17, int i16, int i17, kotlin.jvm.internal.i iVar) {
        d16 = (i17 & 1) != 0 ? 0.0d : d16;
        d17 = (i17 & 2) != 0 ? 0.0d : d17;
        i16 = (i17 & 4) != 0 ? 17 : i16;
        this.f352629a = d16;
        this.f352630b = d17;
        this.f352631c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) obj;
        return Double.compare(this.f352629a, s5Var.f352629a) == 0 && Double.compare(this.f352630b, s5Var.f352630b) == 0 && this.f352631c == s5Var.f352631c;
    }

    public int hashCode() {
        return (((Double.hashCode(this.f352629a) * 31) + Double.hashCode(this.f352630b)) * 31) + Integer.hashCode(this.f352631c);
    }

    public String toString() {
        return "LayoutConfig(X_width=" + this.f352629a + ", X_height=" + this.f352630b + ", gravity=" + this.f352631c + ')';
    }
}
