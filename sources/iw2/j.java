package iw2;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f274800a;

    /* renamed from: b, reason: collision with root package name */
    public final long f274801b;

    /* renamed from: c, reason: collision with root package name */
    public final String f274802c;

    /* renamed from: d, reason: collision with root package name */
    public final int f274803d;

    /* renamed from: e, reason: collision with root package name */
    public final long f274804e;

    public j(String str, long j16, String str2, int i16, long j17) {
        this.f274800a = str;
        this.f274801b = j16;
        this.f274802c = str2;
        this.f274803d = i16;
        this.f274804e = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f274800a, jVar.f274800a) && this.f274801b == jVar.f274801b && kotlin.jvm.internal.o.b(this.f274802c, jVar.f274802c) && this.f274803d == jVar.f274803d && this.f274804e == jVar.f274804e;
    }

    public int hashCode() {
        String str = this.f274800a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f274801b)) * 31;
        String str2 = this.f274802c;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.f274803d)) * 31) + Long.hashCode(this.f274804e);
    }

    public String toString() {
        return "GameLifeConversationInfo(talker=" + this.f274800a + ", msgId=" + this.f274801b + ", externInfo=" + this.f274802c + ", msgType=" + this.f274803d + ", updateTime=" + this.f274804e + ')';
    }
}
