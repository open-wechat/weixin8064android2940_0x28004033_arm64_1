package fs4;

import com.tencent.mm.autogen.mmdata.rpt.ImageQueryTecLogStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f233240a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static long f233241b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static String f233242c = "";

    /* renamed from: d, reason: collision with root package name */
    public static String f233243d = "";

    /* renamed from: e, reason: collision with root package name */
    public static long f233244e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static long f233245f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static long f233246g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static long f233247h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static long f233248i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static long f233249j = 0;

    /* renamed from: k, reason: collision with root package name */
    public static long f233250k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static String f233251l = "";

    /* renamed from: m, reason: collision with root package name */
    public static long f233252m = 0;

    /* renamed from: n, reason: collision with root package name */
    public static long f233253n = 0;

    /* renamed from: o, reason: collision with root package name */
    public static String f233254o = "";

    /* renamed from: p, reason: collision with root package name */
    public static String f233255p = "";

    /* renamed from: q, reason: collision with root package name */
    public static long f233256q = 0;

    /* renamed from: r, reason: collision with root package name */
    public static String f233257r = "";

    /* renamed from: s, reason: collision with root package name */
    public static long f233258s = 0;

    /* renamed from: t, reason: collision with root package name */
    public static long f233259t = 0;

    /* renamed from: u, reason: collision with root package name */
    public static long f233260u = 0;

    /* renamed from: v, reason: collision with root package name */
    public static long f233261v = 0;

    /* renamed from: w, reason: collision with root package name */
    public static String f233262w = "";

    /* renamed from: x, reason: collision with root package name */
    public static String f233263x = "";

    public final void a(int i16, int i17, long j16) {
        m2.j("MicroMsg.ImageQueryTecReporter", "doReportIdentifyFinish >> " + f233262w, null);
        ImageQueryTecLogStruct imageQueryTecLogStruct = new ImageQueryTecLogStruct();
        imageQueryTecLogStruct.f55638d = (long) i16;
        imageQueryTecLogStruct.G = imageQueryTecLogStruct.b("SessionId", f233262w, true);
        imageQueryTecLogStruct.f55660z = f233256q;
        imageQueryTecLogStruct.f55640f = f233241b;
        imageQueryTecLogStruct.f55641g = imageQueryTecLogStruct.b("LatestIdenImage", f233242c, true);
        imageQueryTecLogStruct.f55642h = imageQueryTecLogStruct.b("LatestHistoryIdenedImage", f233243d, true);
        imageQueryTecLogStruct.A = imageQueryTecLogStruct.b("LatestClsHistoryIdenedImage", f233257r, true);
        imageQueryTecLogStruct.f55643i = 0L;
        imageQueryTecLogStruct.f55644j = f233244e;
        imageQueryTecLogStruct.f55651q = f233248i;
        imageQueryTecLogStruct.f55652r = f233249j;
        if (i16 != 6) {
            imageQueryTecLogStruct.f55645k = f233245f;
            imageQueryTecLogStruct.f55646l = f233246g;
            long j17 = i17;
            imageQueryTecLogStruct.f55648n = j17;
            imageQueryTecLogStruct.f55649o = j16;
            imageQueryTecLogStruct.f55647m = f233247h;
            if (i17 != 0) {
                long j18 = f233241b;
                if (j18 != 0) {
                    imageQueryTecLogStruct.f55650p = (j16 - j18) / j17;
                }
            }
        }
        imageQueryTecLogStruct.k();
    }

    public final void b(int i16) {
        m2.j("MicroMsg.ImageQueryTecReporter", "doReportSearch: >> ready report action: " + i16 + ", " + f233262w, null);
        ImageQueryTecLogStruct imageQueryTecLogStruct = new ImageQueryTecLogStruct();
        if (f233252m == 2) {
            if (f233263x.length() == 0) {
                m2.j("MicroMsg.ImageQueryTecReporter", "do report text is empty", null);
                f233250k = 0L;
                f233251l = "";
                f233252m = 0L;
                f233253n = 0L;
                f233254o = "";
                f233255p = "";
                f233258s = 0L;
                f233263x = "";
                return;
            }
        }
        if (f233251l.length() > 0) {
            m2.j("MicroMsg.ImageQueryTecReporter", "doReportSearch: >> to report action: " + i16 + ", " + f233262w, null);
            imageQueryTecLogStruct.f55638d = (long) i16;
            imageQueryTecLogStruct.f55653s = f233250k;
            imageQueryTecLogStruct.G = imageQueryTecLogStruct.b("SessionId", f233262w, true);
            imageQueryTecLogStruct.f55654t = imageQueryTecLogStruct.b("SearchSessionId", f233251l, true);
            imageQueryTecLogStruct.f55655u = f233252m;
            imageQueryTecLogStruct.f55656v = f233253n;
            imageQueryTecLogStruct.f55657w = imageQueryTecLogStruct.b("SugText", f233254o, true);
            imageQueryTecLogStruct.f55658x = imageQueryTecLogStruct.b("SearchConnectText", f233255p, true);
            imageQueryTecLogStruct.f55659y = f233258s;
            imageQueryTecLogStruct.H = imageQueryTecLogStruct.b("SearchQueryText", f233263x, true);
            imageQueryTecLogStruct.k();
            f233250k = 0L;
            f233251l = "";
            f233252m = 0L;
            f233253n = 0L;
            f233254o = "";
            f233255p = "";
            f233258s = 0L;
            f233263x = "";
        }
    }

    public final void c(long j16, long j17, int i16, int i17) {
        m2.j("MicroMsg.ImageQueryTecReporter", "reportPerIdentify >> perNum: " + j16 + ", averPerTime: " + j17 + ", model: " + i16 + ", action: " + i17 + ", sessionId: " + f233262w, null);
        ImageQueryTecLogStruct imageQueryTecLogStruct = new ImageQueryTecLogStruct();
        imageQueryTecLogStruct.f55638d = (long) i17;
        imageQueryTecLogStruct.G = imageQueryTecLogStruct.b("SessionId", f233262w, true);
        imageQueryTecLogStruct.D = j16;
        imageQueryTecLogStruct.E = j17;
        imageQueryTecLogStruct.F = (long) i16;
        imageQueryTecLogStruct.k();
    }
}
