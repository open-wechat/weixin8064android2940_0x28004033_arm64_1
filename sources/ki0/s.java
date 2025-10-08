package ki0;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Long f289665a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f289666b;

    /* renamed from: c, reason: collision with root package name */
    public final String f289667c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f289668d;

    /* renamed from: e, reason: collision with root package name */
    public final String f289669e;

    public s(Long l16, Long l17, String str, Integer num, String str2) {
        this.f289665a = l16;
        this.f289666b = l17;
        this.f289667c = str;
        this.f289668d = num;
        this.f289669e = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f289665a, sVar.f289665a) && kotlin.jvm.internal.o.b(this.f289666b, sVar.f289666b) && kotlin.jvm.internal.o.b(this.f289667c, sVar.f289667c) && kotlin.jvm.internal.o.b(this.f289668d, sVar.f289668d) && kotlin.jvm.internal.o.b(this.f289669e, sVar.f289669e);
    }

    public int hashCode() {
        Long l16 = this.f289665a;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.f289666b;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str = this.f289667c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f289668d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f289669e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FinderLivePublishMediaStreamReporterExtInfo(liveId=" + this.f289665a + ", feedId=" + this.f289666b + ", sdkUserId=" + this.f289667c + ", sdkRoomId=" + this.f289668d + ", anchorNickname=" + this.f289669e + ')';
    }
}
