package vx1;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ux1.j;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f387078a;

    /* renamed from: b, reason: collision with root package name */
    public String f387079b;

    /* renamed from: c, reason: collision with root package name */
    public long f387080c;

    /* renamed from: d, reason: collision with root package name */
    public long f387081d;

    /* renamed from: e, reason: collision with root package name */
    public long f387082e;

    /* renamed from: f, reason: collision with root package name */
    public String f387083f;

    /* renamed from: g, reason: collision with root package name */
    public String f387084g;

    /* renamed from: h, reason: collision with root package name */
    public int f387085h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f387086i;

    /* renamed from: j, reason: collision with root package name */
    public String f387087j;

    /* renamed from: k, reason: collision with root package name */
    public String f387088k;

    /* renamed from: l, reason: collision with root package name */
    public final String f387089l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f387090m;

    /* renamed from: n, reason: collision with root package name */
    public int f387091n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f387092o;

    /* renamed from: p, reason: collision with root package name */
    public int f387093p;

    /* renamed from: q, reason: collision with root package name */
    public int f387094q;

    /* renamed from: r, reason: collision with root package name */
    public final String f387095r;

    public g() {
        this(null, null, 0L, 0L, 0L, null, null, 0, false, null, null, null, false, 0, false, 0, 0, null, 262143, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return o.b(this.f387078a, gVar.f387078a) && o.b(this.f387079b, gVar.f387079b) && this.f387080c == gVar.f387080c && this.f387081d == gVar.f387081d && this.f387082e == gVar.f387082e && o.b(this.f387083f, gVar.f387083f) && o.b(this.f387084g, gVar.f387084g) && this.f387085h == gVar.f387085h && this.f387086i == gVar.f387086i && o.b(this.f387087j, gVar.f387087j) && o.b(this.f387088k, gVar.f387088k) && o.b(this.f387089l, gVar.f387089l) && this.f387090m == gVar.f387090m && this.f387091n == gVar.f387091n && this.f387092o == gVar.f387092o && this.f387093p == gVar.f387093p && this.f387094q == gVar.f387094q && o.b(this.f387095r, gVar.f387095r);
    }

    public int hashCode() {
        String str = this.f387078a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f387079b;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.f387080c)) * 31) + Long.hashCode(this.f387081d)) * 31) + Long.hashCode(this.f387082e)) * 31;
        String str3 = this.f387083f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f387084g;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.f387085h)) * 31) + Boolean.hashCode(this.f387086i)) * 31;
        String str5 = this.f387087j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f387088k;
        return ((((((((((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f387089l.hashCode()) * 31) + Boolean.hashCode(this.f387090m)) * 31) + Integer.hashCode(this.f387091n)) * 31) + Boolean.hashCode(this.f387092o)) * 31) + Integer.hashCode(this.f387093p)) * 31) + Integer.hashCode(this.f387094q)) * 31) + this.f387095r.hashCode();
    }

    public String toString() {
        return "StayTimeStatistics(sessionId=" + this.f387078a + ", pageName=" + this.f387079b + ", stayTimeMs=" + this.f387080c + ", enterTimeMs=" + this.f387081d + ", exitTimeMs=" + this.f387082e + ", clickTabContextId=" + this.f387083f + ", sid=" + this.f387084g + ", reportType=" + this.f387085h + ", isPoi=" + this.f387086i + ", extraInfo=" + this.f387087j + ", enterSourceInfo=" + this.f387088k + ", finderContextID=" + this.f387089l + ", forceUsingMyContextId=" + this.f387090m + ", enterType=" + this.f387091n + ", isFinderChattingUI=" + this.f387092o + ", lastSessionEnterType=" + this.f387093p + ", pageHashCode=" + this.f387094q + ", sdkEnterMethod=" + this.f387095r + ')';
    }

    public g(String str, String str2, long j16, long j17, long j18, String str3, String str4, int i16, boolean z16, String str5, String str6, String str7, boolean z17, int i17, boolean z18, int i18, int i19, String str8, int i26, i iVar) {
        int i27;
        String str9 = (i26 & 1) != 0 ? null : str;
        String str10 = (i26 & 2) != 0 ? null : str2;
        long j19 = (i26 & 4) != 0 ? -1L : j16;
        long j26 = (i26 & 8) != 0 ? -1L : j17;
        long j27 = (i26 & 16) == 0 ? j18 : -1L;
        String str11 = (i26 & 32) != 0 ? null : str3;
        String str12 = (i26 & 64) != 0 ? null : str4;
        if ((i26 & 128) != 0) {
            j[] jVarArr = j.f376747d;
            i27 = 0;
        } else {
            i27 = i16;
        }
        boolean z19 = (i26 & 256) != 0 ? false : z16;
        String str13 = (i26 & 512) != 0 ? null : str5;
        String str14 = (i26 & 1024) != 0 ? null : str6;
        String finderContextID = (i26 & 2048) != 0 ? "" : str7;
        String str15 = str13;
        boolean z26 = (i26 & 4096) != 0 ? false : z17;
        int i28 = (i26 & 8192) != 0 ? 0 : i17;
        boolean z27 = (i26 & 16384) != 0 ? false : z18;
        int i29 = (i26 & 32768) != 0 ? 0 : i18;
        int i36 = (i26 & 65536) != 0 ? 0 : i19;
        String sdkEnterMethod = (i26 & 131072) != 0 ? "" : str8;
        o.g(finderContextID, "finderContextID");
        o.g(sdkEnterMethod, "sdkEnterMethod");
        this.f387078a = str9;
        this.f387079b = str10;
        this.f387080c = j19;
        this.f387081d = j26;
        this.f387082e = j27;
        this.f387083f = str11;
        this.f387084g = str12;
        this.f387085h = i27;
        this.f387086i = z19;
        this.f387087j = str15;
        this.f387088k = str14;
        this.f387089l = finderContextID;
        this.f387090m = z26;
        this.f387091n = i28;
        this.f387092o = z27;
        this.f387093p = i29;
        this.f387094q = i36;
        this.f387095r = sdkEnterMethod;
    }
}
