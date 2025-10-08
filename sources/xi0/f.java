package xi0;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f423948a;

    /* renamed from: b, reason: collision with root package name */
    public final String f423949b;

    /* renamed from: c, reason: collision with root package name */
    public final String f423950c;

    /* renamed from: d, reason: collision with root package name */
    public final String f423951d;

    /* renamed from: e, reason: collision with root package name */
    public final int f423952e;

    public f(long j16, String str, String str2, String str3, int i16) {
        this.f423948a = j16;
        this.f423949b = str;
        this.f423950c = str2;
        this.f423951d = str3;
        this.f423952e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f423948a == fVar.f423948a && kotlin.jvm.internal.o.b(this.f423949b, fVar.f423949b) && kotlin.jvm.internal.o.b(this.f423950c, fVar.f423950c) && kotlin.jvm.internal.o.b(this.f423951d, fVar.f423951d) && this.f423952e == fVar.f423952e;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f423948a) * 31;
        String str = this.f423949b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f423950c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f423951d;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.f423952e);
    }

    public String toString() {
        return "CloseLiveMicInfo(liveId=" + this.f423948a + ", audience=" + this.f423949b + ", micId=" + this.f423950c + ", sdkUserId=" + this.f423951d + ", micType=" + this.f423952e + ')';
    }

    public /* synthetic */ f(long j16, String str, String str2, String str3, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(j16, str, str2, (i17 & 8) != 0 ? null : str3, (i17 & 16) != 0 ? 0 : i16);
    }
}
