package f1;

/* loaded from: classes12.dex */
public final class j2 {

    /* renamed from: e, reason: collision with root package name */
    public static final j2 f225117e = new j2(0, false, 0, 0, 15, null);

    /* renamed from: a, reason: collision with root package name */
    public final int f225118a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f225119b;

    /* renamed from: c, reason: collision with root package name */
    public final int f225120c;

    /* renamed from: d, reason: collision with root package name */
    public final int f225121d;

    public j2(int i16, boolean z16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? 0 : i16;
        z16 = (i19 & 2) != 0 ? true : z16;
        i17 = (i19 & 4) != 0 ? 1 : i17;
        i18 = (i19 & 8) != 0 ? 1 : i18;
        this.f225118a = i16;
        this.f225119b = z16;
        this.f225120c = i17;
        this.f225121d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        if (!(this.f225118a == j2Var.f225118a) || this.f225119b != j2Var.f225119b) {
            return false;
        }
        if (this.f225120c == j2Var.f225120c) {
            return this.f225121d == j2Var.f225121d;
        }
        return false;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f225118a) * 31) + Boolean.hashCode(this.f225119b)) * 31) + Integer.hashCode(this.f225120c)) * 31) + Integer.hashCode(this.f225121d);
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) c3.r.a(this.f225118a)) + ", autoCorrect=" + this.f225119b + ", keyboardType=" + ((Object) c3.s.a(this.f225120c)) + ", imeAction=" + ((Object) c3.k.a(this.f225121d)) + ')';
    }
}
