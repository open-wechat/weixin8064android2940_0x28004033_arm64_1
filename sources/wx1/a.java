package wx1;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public float f417839a;

    /* renamed from: b, reason: collision with root package name */
    public float f417840b;

    /* renamed from: c, reason: collision with root package name */
    public String f417841c;

    /* renamed from: d, reason: collision with root package name */
    public String f417842d;

    /* renamed from: e, reason: collision with root package name */
    public String f417843e;

    /* renamed from: f, reason: collision with root package name */
    public int f417844f;

    /* renamed from: g, reason: collision with root package name */
    public long f417845g;

    /* renamed from: h, reason: collision with root package name */
    public long f417846h;

    /* renamed from: i, reason: collision with root package name */
    public float f417847i;

    /* renamed from: j, reason: collision with root package name */
    public float f417848j;

    /* renamed from: k, reason: collision with root package name */
    public int f417849k;

    /* renamed from: l, reason: collision with root package name */
    public int f417850l;

    /* renamed from: m, reason: collision with root package name */
    public String f417851m;

    /* renamed from: n, reason: collision with root package name */
    public String f417852n;

    /* renamed from: o, reason: collision with root package name */
    public String f417853o;

    /* renamed from: p, reason: collision with root package name */
    public int f417854p;

    /* renamed from: q, reason: collision with root package name */
    public int f417855q;

    public a(float f16, float f17, String str, String str2, String str3, int i16, long j16, long j17, float f18, float f19, int i17, int i18, String str4, String str5, String str6, int i19, int i26, int i27, kotlin.jvm.internal.i iVar) {
        float f26 = (i27 & 1) != 0 ? 0.0f : f16;
        float f27 = (i27 & 2) != 0 ? 0.0f : f17;
        String str7 = (i27 & 4) != 0 ? null : str;
        String str8 = (i27 & 8) != 0 ? null : str2;
        String str9 = (i27 & 16) != 0 ? null : str3;
        int i28 = (i27 & 32) != 0 ? 0 : i16;
        long j18 = (i27 & 64) != 0 ? 0L : j16;
        long j19 = (i27 & 128) == 0 ? j17 : 0L;
        float f28 = (i27 & 256) != 0 ? 0.0f : f18;
        float f29 = (i27 & 512) != 0 ? 0.0f : f19;
        int i29 = (i27 & 1024) != 0 ? 0 : i17;
        int i36 = (i27 & 2048) != 0 ? 0 : i18;
        String str10 = (i27 & 4096) != 0 ? null : str4;
        String str11 = (i27 & 8192) != 0 ? null : str5;
        String str12 = (i27 & 16384) != 0 ? null : str6;
        int i37 = (i27 & 32768) != 0 ? 0 : i19;
        int i38 = (i27 & 65536) != 0 ? 0 : i26;
        this.f417839a = f26;
        this.f417840b = f27;
        this.f417841c = str7;
        this.f417842d = str8;
        this.f417843e = str9;
        this.f417844f = i28;
        this.f417845g = j18;
        this.f417846h = j19;
        this.f417847i = f28;
        this.f417848j = f29;
        this.f417849k = i29;
        this.f417850l = i36;
        this.f417851m = str10;
        this.f417852n = str11;
        this.f417853o = str12;
        this.f417854p = i37;
        this.f417855q = i38;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f417839a, aVar.f417839a) == 0 && Float.compare(this.f417840b, aVar.f417840b) == 0 && o.b(this.f417841c, aVar.f417841c) && o.b(this.f417842d, aVar.f417842d) && o.b(this.f417843e, aVar.f417843e) && this.f417844f == aVar.f417844f && this.f417845g == aVar.f417845g && this.f417846h == aVar.f417846h && Float.compare(this.f417847i, aVar.f417847i) == 0 && Float.compare(this.f417848j, aVar.f417848j) == 0 && this.f417849k == aVar.f417849k && this.f417850l == aVar.f417850l && o.b(this.f417851m, aVar.f417851m) && o.b(this.f417852n, aVar.f417852n) && o.b(this.f417853o, aVar.f417853o) && this.f417854p == aVar.f417854p && this.f417855q == aVar.f417855q;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f417839a) * 31) + Float.hashCode(this.f417840b)) * 31;
        String str = this.f417841c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f417842d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f417843e;
        int iHashCode4 = (((((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.f417844f)) * 31) + Long.hashCode(this.f417845g)) * 31) + Long.hashCode(this.f417846h)) * 31) + Float.hashCode(this.f417847i)) * 31) + Float.hashCode(this.f417848j)) * 31) + Integer.hashCode(this.f417849k)) * 31) + Integer.hashCode(this.f417850l)) * 31;
        String str4 = this.f417851m;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f417852n;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f417853o;
        return ((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.f417854p)) * 31) + Integer.hashCode(this.f417855q);
    }

    public String toString() {
        return "ClickFeed(height=" + this.f417839a + ", width=" + this.f417840b + ", sessionId=" + this.f417841c + ", clickFeedId=" + this.f417842d + ", nickName=" + this.f417843e + ", scene=" + this.f417844f + ", updateTimeMs=" + this.f417845g + ", clickTimeMs=" + this.f417846h + ", itemExposureAreaWeigth=" + this.f417847i + ", screenExposureAreaWeigth=" + this.f417848j + ", itemDirection=" + this.f417849k + ", itemIndex=" + this.f417850l + ", shotScreenJson=" + this.f417851m + ", contextId=" + this.f417852n + ", itemBufffer=" + this.f417853o + ", itemArrayIndex=" + this.f417854p + ", position=" + this.f417855q + ')';
    }
}
