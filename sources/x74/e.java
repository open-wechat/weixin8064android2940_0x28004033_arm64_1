package x74;

import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f421295a;

    /* renamed from: b, reason: collision with root package name */
    public int f421296b;

    /* renamed from: c, reason: collision with root package name */
    public int f421297c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f421298d;

    /* renamed from: e, reason: collision with root package name */
    public final String f421299e;

    /* renamed from: f, reason: collision with root package name */
    public final String f421300f;

    /* renamed from: g, reason: collision with root package name */
    public final int f421301g;

    /* renamed from: h, reason: collision with root package name */
    public final int f421302h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f421303i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f421304j;

    /* renamed from: k, reason: collision with root package name */
    public String f421305k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f421306l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f421307m;

    /* renamed from: n, reason: collision with root package name */
    public final String f421308n;

    /* renamed from: o, reason: collision with root package name */
    public String f421309o;

    /* renamed from: p, reason: collision with root package name */
    public String f421310p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f421311q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f421312r;

    /* renamed from: s, reason: collision with root package name */
    public final f f421313s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f421314t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f421315u;

    /* renamed from: v, reason: collision with root package name */
    public Map f421316v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f421317w;

    public e() {
        this(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388607, null);
    }

    public final void a(int i16) {
        this.f421297c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f421295a, eVar.f421295a) && this.f421296b == eVar.f421296b && this.f421297c == eVar.f421297c && this.f421298d == eVar.f421298d && o.b(this.f421299e, eVar.f421299e) && o.b(this.f421300f, eVar.f421300f) && this.f421301g == eVar.f421301g && this.f421302h == eVar.f421302h && this.f421303i == eVar.f421303i && this.f421304j == eVar.f421304j && o.b(this.f421305k, eVar.f421305k) && o.b(this.f421306l, eVar.f421306l) && o.b(this.f421307m, eVar.f421307m) && o.b(this.f421308n, eVar.f421308n) && o.b(this.f421309o, eVar.f421309o) && o.b(this.f421310p, eVar.f421310p) && this.f421311q == eVar.f421311q && this.f421312r == eVar.f421312r && o.b(this.f421313s, eVar.f421313s) && o.b(this.f421314t, eVar.f421314t) && this.f421315u == eVar.f421315u && o.b(this.f421316v, eVar.f421316v) && this.f421317w == eVar.f421317w;
    }

    public int hashCode() {
        String str = this.f421295a;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f421296b)) * 31) + Integer.hashCode(this.f421297c)) * 31) + Boolean.hashCode(this.f421298d)) * 31;
        String str2 = this.f421299e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f421300f;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.f421301g)) * 31) + Integer.hashCode(this.f421302h)) * 31) + Boolean.hashCode(this.f421303i)) * 31) + Boolean.hashCode(this.f421304j)) * 31;
        String str4 = this.f421305k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f421306l;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f421307m;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f421308n;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f421309o;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f421310p;
        int iHashCode9 = (((((((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.f421311q)) * 31) + Boolean.hashCode(this.f421312r)) * 31) + this.f421313s.hashCode()) * 31;
        Integer num2 = this.f421314t;
        int iHashCode10 = (((iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.f421315u)) * 31;
        Map map = this.f421316v;
        return ((iHashCode10 + (map != null ? map.hashCode() : 0)) * 31) + Boolean.hashCode(this.f421317w);
    }

    public String toString() {
        return "TingItemExt(extInfo=" + this.f421295a + ", playIndex=" + this.f421296b + ", fromScene=" + this.f421297c + ", withFloatBall=" + this.f421298d + ", singerCategoryId=" + this.f421299e + ", categoryName=" + this.f421300f + ", categoryType=" + this.f421301g + ", playMode=" + this.f421302h + ", shuffle=" + this.f421303i + ", isFromSnsTL=" + this.f421304j + ", sourceBizID=" + this.f421305k + ", controlType=" + this.f421306l + ", resetHome=" + this.f421307m + ", controllerSessionBuffer=" + this.f421308n + ", commentId=" + this.f421309o + ", clientId=" + this.f421310p + ", retHomeInAudio=" + this.f421311q + ", mergeWithBaseListenId=" + this.f421312r + ", sessionExt=" + this.f421313s + ", openTabType=" + this.f421314t + ", isAuthor=" + this.f421315u + ", extParams=" + this.f421316v + ", fromJsApi=" + this.f421317w + ')';
    }

    public e(String str, int i16, int i17, boolean z16, String str2, String str3, int i18, int i19, boolean z17, boolean z18, String str4, Integer num, Boolean bool, String str5, String str6, String str7, boolean z19, boolean z26, f fVar, Integer num2, boolean z27, Map map, boolean z28, int i26, kotlin.jvm.internal.i iVar) {
        String str8;
        f sessionExt;
        String str9 = (i26 & 1) != 0 ? null : str;
        int i27 = (i26 & 2) != 0 ? 0 : i16;
        int i28 = (i26 & 4) != 0 ? 0 : i17;
        boolean z29 = (i26 & 8) != 0 ? true : z16;
        String str10 = (i26 & 16) != 0 ? null : str2;
        String str11 = (i26 & 32) != 0 ? null : str3;
        int i29 = (i26 & 64) != 0 ? 0 : i18;
        int i36 = (i26 & 128) != 0 ? 0 : i19;
        boolean z36 = (i26 & 256) != 0 ? false : z17;
        boolean z37 = (i26 & 512) != 0 ? false : z18;
        String str12 = (i26 & 1024) != 0 ? null : str4;
        Integer num3 = (i26 & 2048) != 0 ? null : num;
        Boolean bool2 = (i26 & 4096) != 0 ? null : bool;
        String str13 = (i26 & 8192) != 0 ? null : str5;
        String str14 = (i26 & 16384) != 0 ? null : str6;
        String str15 = (i26 & 32768) != 0 ? null : str7;
        boolean z38 = (i26 & 65536) != 0 ? false : z19;
        boolean z39 = (i26 & 131072) != 0 ? false : z26;
        if ((i26 & 262144) != 0) {
            str8 = str14;
            sessionExt = new f(false, false, false, null, null, null, null, 127, null);
        } else {
            str8 = str14;
            sessionExt = fVar;
        }
        Integer num4 = (i26 & 524288) != 0 ? null : num2;
        boolean z46 = (i26 & 1048576) != 0 ? false : z27;
        Map map2 = (i26 & 2097152) != 0 ? null : map;
        boolean z47 = (i26 & 4194304) != 0 ? false : z28;
        o.g(sessionExt, "sessionExt");
        this.f421295a = str9;
        this.f421296b = i27;
        this.f421297c = i28;
        this.f421298d = z29;
        this.f421299e = str10;
        this.f421300f = str11;
        this.f421301g = i29;
        this.f421302h = i36;
        this.f421303i = z36;
        this.f421304j = z37;
        this.f421305k = str12;
        this.f421306l = num3;
        this.f421307m = bool2;
        this.f421308n = str13;
        this.f421309o = str8;
        this.f421310p = str15;
        this.f421311q = z38;
        this.f421312r = z39;
        this.f421313s = sessionExt;
        this.f421314t = num4;
        this.f421315u = z46;
        this.f421316v = map2;
        this.f421317w = z47;
    }
}
