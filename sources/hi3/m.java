package hi3;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f261953a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f261954b;

    /* renamed from: c, reason: collision with root package name */
    public final String f261955c;

    public m(String str, Long l16, String str2) {
        this.f261953a = str;
        this.f261954b = l16;
        this.f261955c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f261953a, mVar.f261953a) && kotlin.jvm.internal.o.b(this.f261954b, mVar.f261954b) && kotlin.jvm.internal.o.b(this.f261955c, mVar.f261955c);
    }

    public int hashCode() {
        String str = this.f261953a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.f261954b;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.f261955c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FollowContext(followTemplateId=" + this.f261953a + ", followEventId=" + this.f261954b + ", followSongId=" + this.f261955c + ')';
    }
}
