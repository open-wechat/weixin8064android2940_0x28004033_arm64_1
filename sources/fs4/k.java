package fs4;

import com.tencent.mm.autogen.mmdata.rpt.IntelligentMsgActionLogStruct;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.i0;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f233219a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static String f233220b = "";

    /* renamed from: c, reason: collision with root package name */
    public static String f233221c = "";

    /* renamed from: d, reason: collision with root package name */
    public static int f233222d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static String f233223e = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f233224f = "";

    /* renamed from: g, reason: collision with root package name */
    public static String f233225g = "";

    /* renamed from: h, reason: collision with root package name */
    public static int f233226h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f233227i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static String f233228j = "";

    /* renamed from: k, reason: collision with root package name */
    public static int f233229k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static int f233230l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static int f233231m = 0;

    /* renamed from: n, reason: collision with root package name */
    public static long f233232n = 0;

    /* renamed from: o, reason: collision with root package name */
    public static int f233233o = 2;

    /* renamed from: p, reason: collision with root package name */
    public static int f233234p;

    /* renamed from: q, reason: collision with root package name */
    public static int f233235q;

    /* renamed from: r, reason: collision with root package name */
    public static int f233236r;

    /* renamed from: s, reason: collision with root package name */
    public static long f233237s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f233238t;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f233239u;

    public final void a() {
        m2.j("MicroMsg.ImageQueryReporter", "clear search >> " + f233224f, null);
        f233224f = "";
        f233230l = 0;
        f233225g = "";
        f233229k = 0;
        f233237s = 0L;
        f233231m = 0;
        f233228j = "";
    }

    public final void b(int i16) {
        IntelligentMsgActionLogStruct intelligentMsgActionLogStruct = new IntelligentMsgActionLogStruct();
        intelligentMsgActionLogStruct.f55691s = intelligentMsgActionLogStruct.b("Username", f233220b, true);
        intelligentMsgActionLogStruct.f55676d = intelligentMsgActionLogStruct.b("sessionid", f233221c, true);
        intelligentMsgActionLogStruct.f55678f = i16;
        if (i16 == 1) {
            intelligentMsgActionLogStruct.f55679g = f233222d;
            intelligentMsgActionLogStruct.f55682j = intelligentMsgActionLogStruct.b("ExpoQuery", f233223e, true);
            intelligentMsgActionLogStruct.f55692t = f233226h;
        } else if (i16 == 2) {
            intelligentMsgActionLogStruct.f55695w = f233236r;
        } else if (i16 == 4) {
            intelligentMsgActionLogStruct.p(f233225g);
            intelligentMsgActionLogStruct.f55690r = f233227i;
            intelligentMsgActionLogStruct.f55694v = f233235q;
            intelligentMsgActionLogStruct.f55684l = 3L;
            f233229k = 3;
            c(52);
        }
        m2.j("MicroMsg.ImageQueryReporter", "externalReport >> action: " + intelligentMsgActionLogStruct.f55678f, null);
        intelligentMsgActionLogStruct.k();
    }

    public final void c(int i16) {
        IntelligentMsgActionLogStruct intelligentMsgActionLogStruct = new IntelligentMsgActionLogStruct();
        intelligentMsgActionLogStruct.f55691s = intelligentMsgActionLogStruct.b("Username", f233220b, true);
        intelligentMsgActionLogStruct.f55676d = intelligentMsgActionLogStruct.b("sessionid", f233221c, true);
        if ((f233224f.length() == 0) && i16 != 51) {
            m2.j("MicroMsg.ImageQueryReporter", "action: " + i16 + ", searchSessionId is empty, no report", null);
            return;
        }
        intelligentMsgActionLogStruct.f55677e = intelligentMsgActionLogStruct.b("searchsessionid", f233224f, true);
        intelligentMsgActionLogStruct.f55690r = f233227i;
        intelligentMsgActionLogStruct.f55694v = f233235q;
        intelligentMsgActionLogStruct.f55678f = i16;
        if (i16 != 5) {
            switch (i16) {
                case 51:
                    if (!f233238t) {
                        f233238t = true;
                        break;
                    } else {
                        return;
                    }
                case 52:
                    intelligentMsgActionLogStruct.p(f233225g);
                    intelligentMsgActionLogStruct.f55680h = intelligentMsgActionLogStruct.b("PrintQuery", f233228j, true);
                    intelligentMsgActionLogStruct.f55684l = f233229k;
                    break;
                case 53:
                    intelligentMsgActionLogStruct.p(f233225g);
                    break;
                case 54:
                    intelligentMsgActionLogStruct.p(f233225g);
                    intelligentMsgActionLogStruct.f55688p = f233233o;
                    break;
                case 55:
                    intelligentMsgActionLogStruct.p(f233225g);
                    intelligentMsgActionLogStruct.f55686n = f233231m;
                    break;
                case 56:
                    if (f233230l != 0) {
                        intelligentMsgActionLogStruct.p(f233225g);
                        intelligentMsgActionLogStruct.f55685m = f233230l;
                        intelligentMsgActionLogStruct.f55686n = f233231m;
                        intelligentMsgActionLogStruct.f55689q = System.currentTimeMillis() - f233237s;
                        a();
                        break;
                    } else {
                        return;
                    }
                case s1.CTRL_INDEX /* 57 */:
                    if (f233230l <= 0) {
                        intelligentMsgActionLogStruct.p(f233225g);
                        intelligentMsgActionLogStruct.f55685m = f233230l;
                        intelligentMsgActionLogStruct.f55689q = System.currentTimeMillis() - f233237s;
                        a();
                        break;
                    } else {
                        return;
                    }
            }
        } else {
            intelligentMsgActionLogStruct.f55687o = f233232n;
            intelligentMsgActionLogStruct.f55688p = f233233o;
            intelligentMsgActionLogStruct.p(f233225g);
            intelligentMsgActionLogStruct.f55693u = f233234p;
        }
        m2.j("MicroMsg.ImageQueryReporter", "internalReport >> action: " + intelligentMsgActionLogStruct.f55678f, null);
        intelligentMsgActionLogStruct.k();
    }

    public final void d(int i16) {
        m2.j("MicroMsg.ImageQueryReporter", "setSearchPeopleImageCnt >> " + i16 + ' ' + f233224f, null);
        if (f233224f.length() == 0) {
            return;
        }
        f233231m = i16;
    }

    public final void e(String queryText) {
        kotlin.jvm.internal.o.g(queryText, "queryText");
        f233225g = i0.r(queryText, ",", " ", false);
    }

    public final void f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f233237s = jCurrentTimeMillis;
        f233231m = 0;
        f233230l = 0;
        f233239u = false;
        f233224f = String.valueOf(jCurrentTimeMillis);
        f233229k = 0;
    }
}
