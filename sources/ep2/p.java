package ep2;

/* loaded from: classes6.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f222993a;

    /* renamed from: b, reason: collision with root package name */
    public final float f222994b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f222995c;

    /* renamed from: d, reason: collision with root package name */
    public final String f222996d;

    /* renamed from: e, reason: collision with root package name */
    public final String f222997e;

    /* renamed from: f, reason: collision with root package name */
    public final String f222998f;

    public p(int i16, float f16, boolean z16, String str, String str2, String str3, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 1 : i16;
        f16 = (i17 & 2) != 0 ? 0.75f : f16;
        z16 = (i17 & 4) != 0 ? true : z16;
        str = (i17 & 8) != 0 ? null : str;
        str2 = (i17 & 16) != 0 ? null : str2;
        str3 = (i17 & 32) != 0 ? null : str3;
        this.f222993a = i16;
        this.f222994b = f16;
        this.f222995c = z16;
        this.f222996d = str;
        this.f222997e = str2;
        this.f222998f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f222993a == pVar.f222993a && Float.compare(this.f222994b, pVar.f222994b) == 0 && this.f222995c == pVar.f222995c && kotlin.jvm.internal.o.b(this.f222996d, pVar.f222996d) && kotlin.jvm.internal.o.b(this.f222997e, pVar.f222997e) && kotlin.jvm.internal.o.b(this.f222998f, pVar.f222998f);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f222993a) * 31) + Float.hashCode(this.f222994b)) * 31) + Boolean.hashCode(this.f222995c)) * 31;
        String str = this.f222996d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f222997e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f222998f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ScConfig(style=" + this.f222993a + ", peekRatio=" + this.f222994b + ", expandable=" + this.f222995c + ", openPopupWording=" + this.f222996d + ", openPopupTitle=" + this.f222997e + ", transitCommonUxInfo=" + this.f222998f + ')';
    }
}
