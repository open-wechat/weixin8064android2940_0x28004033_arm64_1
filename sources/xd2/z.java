package xd2;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f422784a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422785b;

    /* renamed from: c, reason: collision with root package name */
    public final String f422786c;

    /* renamed from: d, reason: collision with root package name */
    public final String f422787d;

    /* renamed from: e, reason: collision with root package name */
    public final String f422788e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f422789f;

    public z(String sdkUserId, String str, String str2, String str3, String str4, boolean z16) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        this.f422784a = sdkUserId;
        this.f422785b = str;
        this.f422786c = str2;
        this.f422787d = str3;
        this.f422788e = str4;
        this.f422789f = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(this.f422784a, zVar.f422784a) && kotlin.jvm.internal.o.b(this.f422785b, zVar.f422785b) && kotlin.jvm.internal.o.b(this.f422786c, zVar.f422786c) && kotlin.jvm.internal.o.b(this.f422787d, zVar.f422787d) && kotlin.jvm.internal.o.b(this.f422788e, zVar.f422788e) && this.f422789f == zVar.f422789f;
    }

    public int hashCode() {
        int iHashCode = this.f422784a.hashCode() * 31;
        String str = this.f422785b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f422786c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f422787d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f422788e;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.f422789f);
    }

    public String toString() {
        return "MicIntercomData(sdkUserId=" + this.f422784a + ", headUrl=" + this.f422785b + ", userName=" + this.f422786c + ", nickName=" + this.f422787d + ", sessionId=" + this.f422788e + ", isTalking=" + this.f422789f + ')';
    }
}
