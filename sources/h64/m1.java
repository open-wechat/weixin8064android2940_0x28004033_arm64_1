package h64;

/* loaded from: classes5.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f259457a;

    /* renamed from: b, reason: collision with root package name */
    public final String f259458b;

    /* renamed from: c, reason: collision with root package name */
    public final int f259459c;

    /* renamed from: d, reason: collision with root package name */
    public final int f259460d;

    /* renamed from: e, reason: collision with root package name */
    public final String f259461e;

    public m1(String str, String str2, int i16, int i17, String str3) {
        this.f259457a = str;
        this.f259458b = str2;
        this.f259459c = i16;
        this.f259460d = i17;
        this.f259461e = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return kotlin.jvm.internal.o.b(this.f259457a, m1Var.f259457a) && kotlin.jvm.internal.o.b(this.f259458b, m1Var.f259458b) && this.f259459c == m1Var.f259459c && this.f259460d == m1Var.f259460d && kotlin.jvm.internal.o.b(this.f259461e, m1Var.f259461e);
    }

    public int hashCode() {
        String str = this.f259457a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f259458b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f259459c)) * 31) + Integer.hashCode(this.f259460d)) * 31;
        String str3 = this.f259461e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "WeAppJumpParam(username=" + this.f259457a + ", enterPath=" + this.f259458b + ", version=" + this.f259459c + ", versionType=" + this.f259460d + ", extraData=" + this.f259461e + ')';
    }
}
