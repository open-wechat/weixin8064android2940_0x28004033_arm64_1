package nz4;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f315651a;

    /* renamed from: b, reason: collision with root package name */
    public final long f315652b;

    /* renamed from: c, reason: collision with root package name */
    public final String f315653c;

    /* renamed from: d, reason: collision with root package name */
    public final String f315654d;

    /* renamed from: e, reason: collision with root package name */
    public final String f315655e;

    public e(int i16, long j16, String str, String str2, String str3) {
        this.f315651a = i16;
        this.f315652b = j16;
        this.f315653c = str;
        this.f315654d = str2;
        this.f315655e = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f315651a == eVar.f315651a && this.f315652b == eVar.f315652b && kotlin.jvm.internal.o.b(this.f315653c, eVar.f315653c) && kotlin.jvm.internal.o.b(this.f315654d, eVar.f315654d) && kotlin.jvm.internal.o.b(this.f315655e, eVar.f315655e);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f315651a) * 31) + Long.hashCode(this.f315652b)) * 31;
        String str = this.f315653c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f315654d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f315655e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppAttachQueryParams(appType=" + this.f315651a + ", msgId=" + this.f315652b + ", talker=" + this.f315653c + ", mediaId=" + this.f315654d + ", msgContent=" + this.f315655e + ')';
    }
}
