package t43;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f361414a;

    /* renamed from: b, reason: collision with root package name */
    public final String f361415b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f361416c;

    /* renamed from: d, reason: collision with root package name */
    public final int f361417d;

    /* renamed from: e, reason: collision with root package name */
    public final int f361418e;

    public d(String str, String str2, boolean z16, int i16, int i17) {
        this.f361414a = str;
        this.f361415b = str2;
        this.f361416c = z16;
        this.f361417d = i16;
        this.f361418e = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f361414a, dVar.f361414a) && o.b(this.f361415b, dVar.f361415b) && this.f361416c == dVar.f361416c && this.f361417d == dVar.f361417d && this.f361418e == dVar.f361418e;
    }

    public int hashCode() {
        String str = this.f361414a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f361415b;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f361416c)) * 31) + Integer.hashCode(this.f361417d)) * 31) + Integer.hashCode(this.f361418e);
    }

    public String toString() {
        return "LiveParsedInfo(videoCodeCTAG=" + this.f361414a + ", audioCodeCTAG=" + this.f361415b + ", isAudioSupported=" + this.f361416c + ", imageWidth=" + this.f361417d + ", imageHeight=" + this.f361418e + ')';
    }
}
