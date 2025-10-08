package ec5;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f220461a;

    /* renamed from: b, reason: collision with root package name */
    public String f220462b;

    /* renamed from: c, reason: collision with root package name */
    public String f220463c;

    /* renamed from: d, reason: collision with root package name */
    public String f220464d;

    /* renamed from: e, reason: collision with root package name */
    public String f220465e;

    /* renamed from: f, reason: collision with root package name */
    public String f220466f;

    /* renamed from: g, reason: collision with root package name */
    public String f220467g;

    public a(long j16, String str, String str2, String str3, String str4, String str5, String str6, int i16, i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        str = (i16 & 2) != 0 ? "" : str;
        str2 = (i16 & 4) != 0 ? "" : str2;
        str3 = (i16 & 8) != 0 ? "" : str3;
        str4 = (i16 & 16) != 0 ? "" : str4;
        str5 = (i16 & 32) != 0 ? "" : str5;
        str6 = (i16 & 64) != 0 ? "" : str6;
        this.f220461a = j16;
        this.f220462b = str;
        this.f220463c = str2;
        this.f220464d = str3;
        this.f220465e = str4;
        this.f220466f = str5;
        this.f220467g = str6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f220461a == aVar.f220461a && o.b(this.f220462b, aVar.f220462b) && o.b(this.f220463c, aVar.f220463c) && o.b(this.f220464d, aVar.f220464d) && o.b(this.f220465e, aVar.f220465e) && o.b(this.f220466f, aVar.f220466f) && o.b(this.f220467g, aVar.f220467g);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f220461a) * 31;
        String str = this.f220462b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f220463c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f220464d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f220465e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f220466f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f220467g;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "feedObjectId: " + this.f220461a + "  redIconUrl: " + this.f220462b + " jumpTabId: " + this.f220463c + " nonceId: " + this.f220464d + " userName: " + this.f220465e + " finderNickName: " + this.f220466f + " coverUrl: " + this.f220467g;
    }
}
