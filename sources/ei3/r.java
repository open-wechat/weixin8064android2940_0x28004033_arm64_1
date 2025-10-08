package ei3;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public int f221664a;

    /* renamed from: b, reason: collision with root package name */
    public int f221665b;

    /* renamed from: c, reason: collision with root package name */
    public int f221666c;

    /* renamed from: d, reason: collision with root package name */
    public int f221667d;

    /* renamed from: e, reason: collision with root package name */
    public int f221668e;

    /* renamed from: f, reason: collision with root package name */
    public int f221669f;

    /* renamed from: g, reason: collision with root package name */
    public int f221670g;

    /* renamed from: h, reason: collision with root package name */
    public int f221671h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f221672i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f221673j;

    /* renamed from: k, reason: collision with root package name */
    public int f221674k;

    /* renamed from: l, reason: collision with root package name */
    public int f221675l;

    /* renamed from: m, reason: collision with root package name */
    public int f221676m;

    /* renamed from: n, reason: collision with root package name */
    public int f221677n;

    public r(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, boolean z17, int i36, int i37, int i38, int i39, int i46, kotlin.jvm.internal.i iVar) {
        int i47 = (i46 & 1) != 0 ? 0 : i16;
        int i48 = (i46 & 2) != 0 ? 0 : i17;
        int i49 = (i46 & 4) != 0 ? 0 : i18;
        int i56 = (i46 & 8) != 0 ? 0 : i19;
        int i57 = (i46 & 16) != 0 ? 0 : i26;
        int i58 = (i46 & 32) != 0 ? 0 : i27;
        int i59 = (i46 & 64) != 0 ? 0 : i28;
        int i66 = (i46 & 128) != 0 ? 1 : i29;
        boolean z18 = (i46 & 256) != 0 ? false : z16;
        boolean z19 = (i46 & 512) != 0 ? false : z17;
        int i67 = (i46 & 1024) != 0 ? 0 : i36;
        int i68 = (i46 & 2048) != 0 ? 0 : i37;
        int i69 = (i46 & 4096) != 0 ? 0 : i38;
        int i76 = (i46 & 8192) == 0 ? i39 : 0;
        this.f221664a = i47;
        this.f221665b = i48;
        this.f221666c = i49;
        this.f221667d = i56;
        this.f221668e = i57;
        this.f221669f = i58;
        this.f221670g = i59;
        this.f221671h = i66;
        this.f221672i = z18;
        this.f221673j = z19;
        this.f221674k = i67;
        this.f221675l = i68;
        this.f221676m = i69;
        this.f221677n = i76;
    }

    public final int a() {
        return this.f221665b;
    }

    public final int b() {
        return this.f221664a;
    }

    public final int c() {
        return this.f221669f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f221664a == rVar.f221664a && this.f221665b == rVar.f221665b && this.f221666c == rVar.f221666c && this.f221667d == rVar.f221667d && this.f221668e == rVar.f221668e && this.f221669f == rVar.f221669f && this.f221670g == rVar.f221670g && this.f221671h == rVar.f221671h && this.f221672i == rVar.f221672i && this.f221673j == rVar.f221673j && this.f221674k == rVar.f221674k && this.f221675l == rVar.f221675l && this.f221676m == rVar.f221676m && this.f221677n == rVar.f221677n;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((Integer.hashCode(this.f221664a) * 31) + Integer.hashCode(this.f221665b)) * 31) + Integer.hashCode(this.f221666c)) * 31) + Integer.hashCode(this.f221667d)) * 31) + Integer.hashCode(this.f221668e)) * 31) + Integer.hashCode(this.f221669f)) * 31) + Integer.hashCode(this.f221670g)) * 31) + Integer.hashCode(this.f221671h)) * 31) + Boolean.hashCode(this.f221672i)) * 31) + Boolean.hashCode(this.f221673j)) * 31) + Integer.hashCode(this.f221674k)) * 31) + Integer.hashCode(this.f221675l)) * 31) + Integer.hashCode(this.f221676m)) * 31) + Integer.hashCode(this.f221677n);
    }

    public String toString() {
        return "EncodeConfig(targetWidth=" + this.f221664a + ", targetHeight=" + this.f221665b + ", videoBitrate=" + this.f221666c + ", audioBitrate=" + this.f221667d + ", frameRate=" + this.f221668e + ", videoRotate=" + this.f221669f + ", audioSampleRate=" + this.f221670g + ", audioChannelCount=" + this.f221671h + ", needRemux=" + this.f221672i + ", change=" + this.f221673j + ", qpmin=" + this.f221674k + ", qpmax=" + this.f221675l + ", isEnable1080P=" + this.f221677n + ')';
    }
}
