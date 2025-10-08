package s14;

import com.tencent.mm.modelcontrol.VideoTransPara;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f351445a;

    /* renamed from: b, reason: collision with root package name */
    public int f351446b;

    /* renamed from: c, reason: collision with root package name */
    public int f351447c;

    /* renamed from: d, reason: collision with root package name */
    public int f351448d;

    /* renamed from: e, reason: collision with root package name */
    public int f351449e;

    /* renamed from: f, reason: collision with root package name */
    public final int f351450f;

    /* renamed from: g, reason: collision with root package name */
    public int f351451g;

    /* renamed from: h, reason: collision with root package name */
    public int f351452h;

    /* renamed from: i, reason: collision with root package name */
    public int f351453i;

    /* renamed from: j, reason: collision with root package name */
    public int f351454j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f351455k;

    /* renamed from: l, reason: collision with root package name */
    public int f351456l;

    /* renamed from: m, reason: collision with root package name */
    public int f351457m;

    /* renamed from: n, reason: collision with root package name */
    public int f351458n;

    /* renamed from: o, reason: collision with root package name */
    public float f351459o;

    /* renamed from: p, reason: collision with root package name */
    public VideoTransPara f351460p;

    public c(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, boolean z16, int i38, int i39, int i46, float f16, int i47, kotlin.jvm.internal.i iVar) {
        int i48 = (i47 & 1) != 0 ? 0 : i16;
        int i49 = (i47 & 2) != 0 ? 0 : i17;
        int i56 = (i47 & 4) != 0 ? 0 : i18;
        int i57 = (i47 & 8) != 0 ? 0 : i19;
        int i58 = (i47 & 16) != 0 ? 0 : i26;
        int i59 = (i47 & 32) != 0 ? 0 : i27;
        int i66 = (i47 & 64) != 0 ? 0 : i28;
        int i67 = (i47 & 128) != 0 ? 0 : i29;
        int i68 = (i47 & 256) != 0 ? 0 : i36;
        int i69 = (i47 & 512) != 0 ? 0 : i37;
        boolean z17 = (i47 & 1024) != 0 ? false : z16;
        int i76 = (i47 & 2048) != 0 ? 0 : i38;
        int i77 = (i47 & 4096) == 0 ? i39 : 0;
        int i78 = (i47 & 8192) != 0 ? 2 : i46;
        float f17 = (i47 & 16384) != 0 ? 1.3f : f16;
        this.f351445a = i48;
        this.f351446b = i49;
        this.f351447c = i56;
        this.f351448d = i57;
        this.f351449e = i58;
        this.f351450f = i59;
        this.f351451g = i66;
        this.f351452h = i67;
        this.f351453i = i68;
        this.f351454j = i69;
        this.f351455k = z17;
        this.f351456l = i76;
        this.f351457m = i77;
        this.f351458n = i78;
        this.f351459o = f17;
        this.f351460p = new VideoTransPara();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f351445a == cVar.f351445a && this.f351446b == cVar.f351446b && this.f351447c == cVar.f351447c && this.f351448d == cVar.f351448d && this.f351449e == cVar.f351449e && this.f351450f == cVar.f351450f && this.f351451g == cVar.f351451g && this.f351452h == cVar.f351452h && this.f351453i == cVar.f351453i && this.f351454j == cVar.f351454j && this.f351455k == cVar.f351455k && this.f351456l == cVar.f351456l && this.f351457m == cVar.f351457m && this.f351458n == cVar.f351458n && Float.compare(this.f351459o, cVar.f351459o) == 0;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Integer.hashCode(this.f351445a) * 31) + Integer.hashCode(this.f351446b)) * 31) + Integer.hashCode(this.f351447c)) * 31) + Integer.hashCode(this.f351448d)) * 31) + Integer.hashCode(this.f351449e)) * 31) + Integer.hashCode(this.f351450f)) * 31) + Integer.hashCode(this.f351451g)) * 31) + Integer.hashCode(this.f351452h)) * 31) + Integer.hashCode(this.f351453i)) * 31) + Integer.hashCode(this.f351454j)) * 31) + Boolean.hashCode(this.f351455k)) * 31) + Integer.hashCode(this.f351456l)) * 31) + Integer.hashCode(this.f351457m)) * 31) + Integer.hashCode(this.f351458n)) * 31) + Float.hashCode(this.f351459o);
    }

    public String toString() {
        return "EncodeConfig(targetWidth=" + this.f351445a + ", targetHeight=" + this.f351446b + ", videoBitrate=" + this.f351447c + ", audioBitrate=" + this.f351448d + ", frameRate=" + this.f351449e + ", videoRotate=" + this.f351450f + ", duration=" + this.f351451g + ", iFrame=" + this.f351452h + ", profileIndex=" + this.f351453i + ", presetIndex=" + this.f351454j + ", isDefault=" + this.f351455k + ", thumbSize=" + this.f351456l + ", audioSampleRate=" + this.f351457m + ", recorderType=" + this.f351458n + ", exceedVideoBitrateTolerance=" + this.f351459o + ')';
    }
}
