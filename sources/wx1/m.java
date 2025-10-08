package wx1;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public String f417907a;

    /* renamed from: b, reason: collision with root package name */
    public long f417908b;

    /* renamed from: c, reason: collision with root package name */
    public long f417909c;

    /* renamed from: d, reason: collision with root package name */
    public int f417910d;

    /* renamed from: e, reason: collision with root package name */
    public float f417911e;

    /* renamed from: f, reason: collision with root package name */
    public float f417912f;

    /* renamed from: g, reason: collision with root package name */
    public String f417913g;

    /* renamed from: h, reason: collision with root package name */
    public int f417914h;

    /* renamed from: i, reason: collision with root package name */
    public long f417915i;

    /* renamed from: j, reason: collision with root package name */
    public long f417916j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f417917k;

    /* renamed from: l, reason: collision with root package name */
    public int f417918l;

    /* renamed from: m, reason: collision with root package name */
    public int f417919m;

    /* renamed from: n, reason: collision with root package name */
    public float f417920n;

    /* renamed from: o, reason: collision with root package name */
    public float f417921o;

    /* renamed from: p, reason: collision with root package name */
    public int f417922p;

    /* renamed from: q, reason: collision with root package name */
    public int f417923q;

    /* renamed from: r, reason: collision with root package name */
    public int f417924r;

    /* renamed from: s, reason: collision with root package name */
    public int f417925s;

    /* renamed from: t, reason: collision with root package name */
    public String f417926t;

    /* renamed from: u, reason: collision with root package name */
    public String f417927u;

    /* renamed from: v, reason: collision with root package name */
    public String f417928v;

    /* renamed from: w, reason: collision with root package name */
    public final int f417929w;

    /* renamed from: x, reason: collision with root package name */
    public final int f417930x;

    /* renamed from: y, reason: collision with root package name */
    public String f417931y;

    public m(String str, long j16, long j17, int i16, float f16, float f17, String str2, int i17, long j18, long j19, boolean z16, int i18, int i19, float f18, float f19, int i26, int i27, int i28, int i29, String str3, String str4, String str5, int i36, int i37, String str6, int i38, kotlin.jvm.internal.i iVar) {
        String str7 = (i38 & 1) != 0 ? null : str;
        long j26 = (i38 & 2) != 0 ? 0L : j16;
        long j27 = (i38 & 4) != 0 ? 0L : j17;
        int i39 = (i38 & 8) != 0 ? 0 : i16;
        float f26 = (i38 & 16) != 0 ? 0.0f : f16;
        float f27 = (i38 & 32) != 0 ? 0.0f : f17;
        String str8 = (i38 & 64) != 0 ? null : str2;
        int i46 = (i38 & 128) != 0 ? 0 : i17;
        long j28 = (i38 & 256) != 0 ? 0L : j18;
        long j29 = (i38 & 512) != 0 ? 0L : j19;
        boolean z17 = (i38 & 1024) != 0 ? false : z16;
        int i47 = (i38 & 2048) != 0 ? 0 : i18;
        int i48 = (i38 & 4096) != 0 ? 0 : i19;
        float f28 = (i38 & 8192) != 0 ? 0.0f : f18;
        float f29 = (i38 & 16384) != 0 ? 0.0f : f19;
        int i49 = (i38 & 32768) != 0 ? -1 : i26;
        int i56 = (i38 & 65536) != 0 ? -1 : i27;
        int i57 = (i38 & 131072) != 0 ? -1 : i28;
        int i58 = (i38 & 262144) != 0 ? -1 : i29;
        String str9 = (i38 & 524288) != 0 ? null : str3;
        String str10 = (i38 & 1048576) != 0 ? null : str4;
        String str11 = (i38 & 2097152) != 0 ? null : str5;
        int i59 = (i38 & 4194304) != 0 ? 0 : i36;
        int i66 = (i38 & 8388608) != 0 ? 0 : i37;
        String str12 = (i38 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : str6;
        this.f417907a = str7;
        this.f417908b = j26;
        this.f417909c = j27;
        this.f417910d = i39;
        this.f417911e = f26;
        this.f417912f = f27;
        this.f417913g = str8;
        this.f417914h = i46;
        this.f417915i = j28;
        this.f417916j = j29;
        this.f417917k = z17;
        this.f417918l = i47;
        this.f417919m = i48;
        this.f417920n = f28;
        this.f417921o = f29;
        this.f417922p = i49;
        this.f417923q = i56;
        this.f417924r = i57;
        this.f417925s = i58;
        this.f417926t = str9;
        this.f417927u = str10;
        this.f417928v = str11;
        this.f417929w = i59;
        this.f417930x = i66;
        this.f417931y = str12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.f417907a, mVar.f417907a) && this.f417908b == mVar.f417908b && this.f417909c == mVar.f417909c && this.f417910d == mVar.f417910d && Float.compare(this.f417911e, mVar.f417911e) == 0 && Float.compare(this.f417912f, mVar.f417912f) == 0 && o.b(this.f417913g, mVar.f417913g) && this.f417914h == mVar.f417914h && this.f417915i == mVar.f417915i && this.f417916j == mVar.f417916j && this.f417917k == mVar.f417917k && this.f417918l == mVar.f417918l && this.f417919m == mVar.f417919m && Float.compare(this.f417920n, mVar.f417920n) == 0 && Float.compare(this.f417921o, mVar.f417921o) == 0 && this.f417922p == mVar.f417922p && this.f417923q == mVar.f417923q && this.f417924r == mVar.f417924r && this.f417925s == mVar.f417925s && o.b(this.f417926t, mVar.f417926t) && o.b(this.f417927u, mVar.f417927u) && o.b(this.f417928v, mVar.f417928v) && this.f417929w == mVar.f417929w && this.f417930x == mVar.f417930x && o.b(this.f417931y, mVar.f417931y);
    }

    public int hashCode() {
        String str = this.f417907a;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.f417908b)) * 31) + Long.hashCode(this.f417909c)) * 31) + Integer.hashCode(this.f417910d)) * 31) + Float.hashCode(this.f417911e)) * 31) + Float.hashCode(this.f417912f)) * 31;
        String str2 = this.f417913g;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f417914h)) * 31) + Long.hashCode(this.f417915i)) * 31) + Long.hashCode(this.f417916j)) * 31) + Boolean.hashCode(this.f417917k)) * 31) + Integer.hashCode(this.f417918l)) * 31) + Integer.hashCode(this.f417919m)) * 31) + Float.hashCode(this.f417920n)) * 31) + Float.hashCode(this.f417921o)) * 31) + Integer.hashCode(this.f417922p)) * 31) + Integer.hashCode(this.f417923q)) * 31) + Integer.hashCode(this.f417924r)) * 31) + Integer.hashCode(this.f417925s)) * 31;
        String str3 = this.f417926t;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f417927u;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f417928v;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Integer.hashCode(this.f417929w)) * 31) + Integer.hashCode(this.f417930x)) * 31;
        String str6 = this.f417931y;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "WaterFeed(sessionId=" + this.f417907a + ", startExposureMs=" + this.f417908b + ", endExposureMs=" + this.f417909c + ", disAppearType=" + this.f417910d + ", itemExposureAreaWeigth=" + this.f417911e + ", screenExposureAreaWeigth=" + this.f417912f + ", contextId=" + this.f417913g + ", scene=" + this.f417914h + ", updateTimeMs=" + this.f417915i + ", itemExposureTimeMs=" + this.f417916j + ", isShowing=" + this.f417917k + ", x=" + this.f417918l + ", y=" + this.f417919m + ", height=" + this.f417920n + ", width=" + this.f417921o + ", position=" + this.f417922p + ", itemPosition=" + this.f417923q + ", itemPos=" + this.f417924r + ", itemArrayIndex=" + this.f417925s + ", feedId=" + this.f417926t + ", userName=" + this.f417927u + ", nickName=" + this.f417928v + ", commentCount=" + this.f417929w + ", likeCount=" + this.f417930x + ", itemBufffer=" + this.f417931y + ')';
    }
}
