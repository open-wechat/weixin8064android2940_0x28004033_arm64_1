package sx4;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f359503a;

    /* renamed from: b, reason: collision with root package name */
    public final long f359504b;

    /* renamed from: c, reason: collision with root package name */
    public final String f359505c;

    /* renamed from: d, reason: collision with root package name */
    public final String f359506d;

    /* renamed from: e, reason: collision with root package name */
    public final String f359507e;

    /* renamed from: f, reason: collision with root package name */
    public final String f359508f;

    /* renamed from: g, reason: collision with root package name */
    public final long f359509g;

    public a(String str, long j16, String str2, String str3, String str4, String str5, long j17) {
        this.f359503a = str;
        this.f359504b = j16;
        this.f359505c = str2;
        this.f359506d = str3;
        this.f359507e = str4;
        this.f359508f = str5;
        this.f359509g = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f359503a, aVar.f359503a) && this.f359504b == aVar.f359504b && o.b(this.f359505c, aVar.f359505c) && o.b(this.f359506d, aVar.f359506d) && o.b(this.f359507e, aVar.f359507e) && o.b(this.f359508f, aVar.f359508f) && this.f359509g == aVar.f359509g;
    }

    public int hashCode() {
        String str = this.f359503a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f359504b)) * 31;
        String str2 = this.f359505c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f359506d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f359507e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f359508f;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Long.hashCode(this.f359509g);
    }

    public String toString() {
        return "ThumbInfo{dataId: " + this.f359503a + "hostMsgId: " + this.f359504b + "hostMsgTalker: " + this.f359505c + "url: " + this.f359506d + "aesKey: " + this.f359507e + "md5: " + this.f359508f + "imageSize: " + this.f359509g + '}';
    }
}
