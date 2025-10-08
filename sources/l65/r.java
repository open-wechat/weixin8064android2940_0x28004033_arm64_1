package l65;

import android.util.Size;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Size f296223a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296224b;

    /* renamed from: c, reason: collision with root package name */
    public final int f296225c;

    /* renamed from: d, reason: collision with root package name */
    public final int f296226d;

    /* renamed from: e, reason: collision with root package name */
    public final int f296227e;

    /* renamed from: f, reason: collision with root package name */
    public final int f296228f;

    /* renamed from: g, reason: collision with root package name */
    public final int f296229g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f296230h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f296231i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f296232j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f296233k;

    /* renamed from: l, reason: collision with root package name */
    public int f296234l;

    /* renamed from: m, reason: collision with root package name */
    public final Size f296235m;

    /* renamed from: n, reason: collision with root package name */
    public int f296236n;

    /* renamed from: o, reason: collision with root package name */
    public int f296237o;

    /* renamed from: p, reason: collision with root package name */
    public int f296238p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f296239q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f296240r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f296241s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f296242t;

    public r(Size targetSize, int i16, int i17, int i18, int i19, int i26, int i27, boolean z16, boolean z17, boolean z18, boolean z19, int i28, Size size, int i29, kotlin.jvm.internal.i iVar) {
        int i36 = (i29 & 8) != 0 ? 1 : i18;
        int i37 = (i29 & 16) != 0 ? 48000 : i19;
        int i38 = (i29 & 32) != 0 ? 44100 : i26;
        int i39 = (i29 & 64) != 0 ? 1 : i27;
        boolean z26 = (i29 & 128) != 0 ? true : z16;
        boolean z27 = (i29 & 256) != 0 ? false : z17;
        boolean z28 = (i29 & 512) != 0 ? true : z18;
        boolean z29 = (i29 & 1024) == 0 ? z19 : false;
        int i46 = (i29 & 2048) != 0 ? -1 : i28;
        Size size2 = (i29 & 4096) != 0 ? null : size;
        kotlin.jvm.internal.o.g(targetSize, "targetSize");
        this.f296223a = targetSize;
        this.f296224b = i16;
        this.f296225c = i17;
        this.f296226d = i36;
        this.f296227e = i37;
        this.f296228f = i38;
        this.f296229g = i39;
        this.f296230h = z26;
        this.f296231i = z27;
        this.f296232j = z28;
        this.f296233k = z29;
        this.f296234l = i46;
        this.f296235m = size2;
        this.f296239q = true;
        this.f296240r = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f296223a, rVar.f296223a) && this.f296224b == rVar.f296224b && this.f296225c == rVar.f296225c && this.f296226d == rVar.f296226d && this.f296227e == rVar.f296227e && this.f296228f == rVar.f296228f && this.f296229g == rVar.f296229g && this.f296230h == rVar.f296230h && this.f296231i == rVar.f296231i && this.f296232j == rVar.f296232j && this.f296233k == rVar.f296233k && this.f296234l == rVar.f296234l && kotlin.jvm.internal.o.b(this.f296235m, rVar.f296235m);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.f296223a.hashCode() * 31) + Integer.hashCode(this.f296224b)) * 31) + Integer.hashCode(this.f296225c)) * 31) + Integer.hashCode(this.f296226d)) * 31) + Integer.hashCode(this.f296227e)) * 31) + Integer.hashCode(this.f296228f)) * 31) + Integer.hashCode(this.f296229g)) * 31) + Boolean.hashCode(this.f296230h)) * 31) + Boolean.hashCode(this.f296231i)) * 31) + Boolean.hashCode(this.f296232j)) * 31) + Boolean.hashCode(this.f296233k)) * 31) + Integer.hashCode(this.f296234l)) * 31;
        Size size = this.f296235m;
        return iHashCode + (size == null ? 0 : size.hashCode());
    }

    public String toString() {
        return "VideoOutputConfig(targetSize=" + this.f296223a + ", videoBitrate=" + this.f296224b + ", fps=" + this.f296225c + ", iFrameInterval=" + this.f296226d + ", audioBitrate=" + this.f296227e + ", audioSampleRate=" + this.f296228f + ", audioChannelCount=" + this.f296229g + ", highProfileEnable=" + this.f296230h + ", limitProfileLevelEnable=" + this.f296231i + ", aacEncodeNeedCodecSpecificData=" + this.f296232j + ", outputHevc=" + this.f296233k + ", suggestParallelCount=" + this.f296234l + ", renderSize=" + this.f296235m + ')';
    }
}
