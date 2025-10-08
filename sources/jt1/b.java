package jt1;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f284121a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284122b;

    /* renamed from: c, reason: collision with root package name */
    public final String f284123c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f284124d;

    /* renamed from: e, reason: collision with root package name */
    public final int f284125e;

    /* renamed from: f, reason: collision with root package name */
    public String f284126f;

    public b(String keyword, String str, String str2, boolean z16, int i16, String str3, int i17, i iVar) {
        keyword = (i17 & 1) != 0 ? "" : keyword;
        str = (i17 & 2) != 0 ? null : str;
        str2 = (i17 & 4) != 0 ? null : str2;
        z16 = (i17 & 8) != 0 ? false : z16;
        i16 = (i17 & 16) != 0 ? 10 : i16;
        str3 = (i17 & 32) != 0 ? null : str3;
        o.g(keyword, "keyword");
        this.f284121a = keyword;
        this.f284122b = str;
        this.f284123c = str2;
        this.f284124d = z16;
        this.f284125e = i16;
        this.f284126f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f284121a, bVar.f284121a) && o.b(this.f284122b, bVar.f284122b) && o.b(this.f284123c, bVar.f284123c) && this.f284124d == bVar.f284124d && this.f284125e == bVar.f284125e && o.b(this.f284126f, bVar.f284126f);
    }

    public int hashCode() {
        int iHashCode = this.f284121a.hashCode() * 31;
        String str = this.f284122b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f284123c;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.f284124d)) * 31) + Integer.hashCode(this.f284125e)) * 31;
        String str3 = this.f284126f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LuckyBagInfo(keyword=" + this.f284121a + ", traceId=" + this.f284122b + ", appId=" + this.f284123c + ", hasLuckyBag=" + this.f284124d + ", interval=" + this.f284125e + ", url=" + this.f284126f + ')';
    }
}
