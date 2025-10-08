package ns1;

import gl.p3;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f314004a;

    /* renamed from: b, reason: collision with root package name */
    public int f314005b;

    /* renamed from: c, reason: collision with root package name */
    public long f314006c;

    /* renamed from: d, reason: collision with root package name */
    public long f314007d;

    /* renamed from: e, reason: collision with root package name */
    public long f314008e;

    /* renamed from: f, reason: collision with root package name */
    public String f314009f;

    /* renamed from: g, reason: collision with root package name */
    public int f314010g;

    /* renamed from: h, reason: collision with root package name */
    public int f314011h;

    /* renamed from: i, reason: collision with root package name */
    public String f314012i;

    /* renamed from: j, reason: collision with root package name */
    public long f314013j;

    /* renamed from: k, reason: collision with root package name */
    public int f314014k;

    /* renamed from: l, reason: collision with root package name */
    public long f314015l;

    /* renamed from: m, reason: collision with root package name */
    public String f314016m;

    /* renamed from: n, reason: collision with root package name */
    public int f314017n;

    /* renamed from: o, reason: collision with root package name */
    public int f314018o;

    /* renamed from: p, reason: collision with root package name */
    public int f314019p;

    /* renamed from: q, reason: collision with root package name */
    public int f314020q;

    /* renamed from: r, reason: collision with root package name */
    public int f314021r;

    /* renamed from: s, reason: collision with root package name */
    public int f314022s;

    /* renamed from: t, reason: collision with root package name */
    public String f314023t;

    public c() {
        this.f314022s = 1;
        this.f314023t = "";
    }

    public void a(p3 p3Var) {
        this.f314004a = p3Var.field_appId;
        this.f314005b = p3Var.field_scene;
        long j16 = p3Var.field_startSize;
        this.f314006c = j16;
        long j17 = p3Var.field_downloadedSize - j16;
        this.f314007d = j17;
        if (j17 < 0) {
            j17 = 0;
        }
        this.f314007d = j17;
        this.f314008e = p3Var.field_totalSize;
        this.f314009f = p3Var.field_downloadUrl;
        this.f314010g = p3Var.field_errCode;
        this.f314011h = p3Var.field_downloaderType;
        this.f314012i = p3Var.field_channelId;
        long jCurrentTimeMillis = p3Var.field_finishTime;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j18 = p3Var.field_startTime;
        if (j18 == 0) {
            this.f314013j = 0L;
        } else {
            this.f314013j = (jCurrentTimeMillis - j18) / 1000;
        }
        if (this.f314013j < 0) {
            this.f314013j = 0L;
        }
        this.f314014k = p3Var.field_startState;
        this.f314015l = p3Var.field_downloadId;
        this.f314016m = p3Var.field_extInfo;
        this.f314017n = p3Var.field_reserveInWifi ? 1 : 0;
        this.f314018o = p3Var.field_startScene;
        this.f314019p = p3Var.field_uiarea;
        this.f314020q = p3Var.field_noticeId;
        this.f314021r = p3Var.field_ssid;
        this.f314022s = p3Var.field_downloadType;
        this.f314023t = p3Var.field_userSessionId;
    }

    public c(String str, int i16, long j16, String str2, String str3, int i17) {
        this.f314022s = 1;
        this.f314023t = "";
        this.f314004a = str;
        this.f314005b = i16;
        this.f314015l = j16;
        this.f314012i = str2;
        this.f314016m = str3;
        this.f314017n = i17;
    }

    public c(String str, long j16, String str2, long j17, int i16) {
        this.f314022s = 1;
        this.f314023t = "";
        this.f314004a = str;
        this.f314015l = j16;
        this.f314012i = str2;
        this.f314013j = j17;
        this.f314017n = i16;
    }

    public c(String str, int i16, String str2, int i17, int i18, int i19, int i26) {
        this.f314023t = "";
        this.f314004a = str;
        this.f314005b = i16;
        this.f314018o = i16;
        this.f314016m = str2;
        this.f314017n = this.f314017n;
        this.f314019p = i17;
        this.f314020q = i19;
        this.f314021r = i18;
        this.f314022s = i26;
    }
}
