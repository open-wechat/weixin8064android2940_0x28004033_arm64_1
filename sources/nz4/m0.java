package nz4;

/* loaded from: classes6.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f315710a;

    /* renamed from: b, reason: collision with root package name */
    public final String f315711b;

    /* renamed from: c, reason: collision with root package name */
    public final int f315712c;

    /* renamed from: d, reason: collision with root package name */
    public final int f315713d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f315714e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f315715f;

    public m0(String prefix, String suffix, int i16, int i17, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        this.f315710a = prefix;
        this.f315711b = suffix;
        this.f315712c = i16;
        this.f315713d = i17;
        this.f315714e = z16;
        this.f315715f = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.o.b(this.f315710a, m0Var.f315710a) && kotlin.jvm.internal.o.b(this.f315711b, m0Var.f315711b) && this.f315712c == m0Var.f315712c && this.f315713d == m0Var.f315713d && this.f315714e == m0Var.f315714e && this.f315715f == m0Var.f315715f;
    }

    public int hashCode() {
        return (((((((((this.f315710a.hashCode() * 31) + this.f315711b.hashCode()) * 31) + Integer.hashCode(this.f315712c)) * 31) + Integer.hashCode(this.f315713d)) * 31) + Boolean.hashCode(this.f315714e)) * 31) + Boolean.hashCode(this.f315715f);
    }

    public String toString() {
        return "FileMatchRule(prefix=" + this.f315710a + ", suffix=" + this.f315711b + ", labelResId=" + this.f315712c + ", resultId=" + this.f315713d + ", ignoreCase=" + this.f315714e + ", isDebugOnly=" + this.f315715f + ')';
    }

    public /* synthetic */ m0(String str, String str2, int i16, int i17, boolean z16, boolean z17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, str2, i16, i17, (i18 & 16) != 0 ? false : z16, (i18 & 32) != 0 ? false : z17);
    }
}
