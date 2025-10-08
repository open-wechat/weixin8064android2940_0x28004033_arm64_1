package ng3;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f311144a;

    /* renamed from: b, reason: collision with root package name */
    public final int f311145b;

    /* renamed from: c, reason: collision with root package name */
    public final String f311146c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f311147d;

    /* renamed from: e, reason: collision with root package name */
    public final int f311148e;

    public b(Integer num, int i16, String str, Integer num2, int i17, int i18, kotlin.jvm.internal.i iVar) {
        num2 = (i18 & 8) != 0 ? -1 : num2;
        i17 = (i18 & 16) != 0 ? 1 : i17;
        this.f311144a = num;
        this.f311145b = i16;
        this.f311146c = str;
        this.f311147d = num2;
        this.f311148e = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f311144a, bVar.f311144a) && this.f311145b == bVar.f311145b && kotlin.jvm.internal.o.b(this.f311146c, bVar.f311146c) && kotlin.jvm.internal.o.b(this.f311147d, bVar.f311147d) && this.f311148e == bVar.f311148e;
    }

    public int hashCode() {
        Integer num = this.f311144a;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.f311145b)) * 31;
        String str = this.f311146c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f311147d;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.f311148e);
    }

    public String toString() {
        return "ReportInfo(bizUin=" + this.f311144a + ", scene=" + this.f311145b + ", sessionId=" + this.f311146c + ", eventType=" + this.f311147d + ", subScene=" + this.f311148e + ')';
    }
}
