package w0;

/* loaded from: classes12.dex */
public final class j2 {

    /* renamed from: c, reason: collision with root package name */
    public static final j2 f387942c;

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f387943d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f387944a;

    /* renamed from: b, reason: collision with root package name */
    public final long f387945b;

    static {
        long j16 = i3.k.f266502c;
        f387942c = new j2(false, j16, Float.NaN, Float.NaN, true, false, null);
        f387943d = new j2(true, j16, Float.NaN, Float.NaN, true, false, null);
    }

    public j2(boolean z16, long j16, float f16, float f17, boolean z17, boolean z18, kotlin.jvm.internal.i iVar) {
        this.f387944a = z16;
        this.f387945b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        if (this.f387944a != j2Var.f387944a) {
            return false;
        }
        return ((this.f387945b > j2Var.f387945b ? 1 : (this.f387945b == j2Var.f387945b ? 0 : -1)) == 0) && i3.h.a(Float.NaN, Float.NaN) && i3.h.a(Float.NaN, Float.NaN);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f387944a) * 31;
        int i16 = i3.k.f266503d;
        return ((((((((iHashCode + Long.hashCode(this.f387945b)) * 31) + Float.hashCode(Float.NaN)) * 31) + Float.hashCode(Float.NaN)) * 31) + Boolean.hashCode(true)) * 31) + Boolean.hashCode(false);
    }

    public String toString() {
        if (this.f387944a) {
            return "MagnifierStyle.TextDefault";
        }
        return "MagnifierStyle(size=" + ((Object) i3.k.c(this.f387945b)) + ", cornerRadius=" + ((Object) i3.h.b(Float.NaN)) + ", elevation=" + ((Object) i3.h.b(Float.NaN)) + ", clippingEnabled=true, fishEyeEnabled=false)";
    }
}
