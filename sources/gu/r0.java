package gu;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static long f256020b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static long f256021c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f256022d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static String f256023e = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f256024f;

    /* renamed from: i, reason: collision with root package name */
    public static volatile boolean f256027i;

    /* renamed from: j, reason: collision with root package name */
    public static final r4 f256028j;

    /* renamed from: k, reason: collision with root package name */
    public static long f256029k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f256030l;

    /* renamed from: m, reason: collision with root package name */
    public static String f256031m;

    /* renamed from: n, reason: collision with root package name */
    public static String f256032n;

    /* renamed from: o, reason: collision with root package name */
    public static String f256033o;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f256034p;

    /* renamed from: q, reason: collision with root package name */
    public static int f256035q;

    /* renamed from: r, reason: collision with root package name */
    public static int f256036r;

    /* renamed from: s, reason: collision with root package name */
    public static int f256037s;

    /* renamed from: t, reason: collision with root package name */
    public static String f256038t;

    /* renamed from: u, reason: collision with root package name */
    public static int f256039u;

    /* renamed from: v, reason: collision with root package name */
    public static String f256040v;

    /* renamed from: w, reason: collision with root package name */
    public static int f256041w;

    /* renamed from: x, reason: collision with root package name */
    public static com.tencent.mm.storage.p3 f256042x;

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f256019a = new r0();

    /* renamed from: g, reason: collision with root package name */
    public static Map f256025g = ph5.q0.f327432d;

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedList f256026h = new LinkedList();

    static {
        r4 r4VarM = r4.M("brandService_accounts");
        f256028j = r4VarM;
        f256029k = r4VarM.p("lastBoxExposeReaTimeReportTime", System.currentTimeMillis());
        f256031m = "-1";
        f256032n = "-1";
        f256033o = "-1";
        f256037s = -1;
        f256041w = -1;
    }

    public final String a(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "lstExpTime_" + str + '}';
    }

    public final String b(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "totalExpTime_" + str + '}';
    }

    public final Map c() {
        oh5.l[] lVarArr = new oh5.l[4];
        com.tencent.wechat.aff.brand_service.a aVarD = cv.n2.f206282a.d();
        String strB = aVarD != null ? aVarD.b() : null;
        if (strB == null) {
            strB = "";
        }
        lVarArr[0] = new oh5.l("custom_session_id", strB);
        lVarArr[1] = new oh5.l("pos", String.valueOf(f256037s));
        lVarArr[2] = new oh5.l("new_noti_count", String.valueOf(f256035q));
        lVarArr[3] = new oh5.l("new_message_count", String.valueOf(f256036r));
        return ph5.c1.j(lVarArr);
    }

    public final Map d(int i16) {
        return ph5.c1.j(new oh5.l("pos", String.valueOf(i16)), new oh5.l("new_noti_count", String.valueOf(f256035q)), new oh5.l("new_message_count", String.valueOf(f256036r)));
    }

    public final void e(String str, int i16, com.tencent.mm.storage.p3 p3Var) {
        if (p3Var == null) {
            return;
        }
        cv.n2 n2Var = cv.n2.f206282a;
        if (!cv.n2.f206287f) {
            f256040v = str;
            f256041w = i16;
            f256042x = p3Var;
        } else {
            int iG1 = p3Var.g1();
            String str2 = f256032n;
            f256033o = str2;
            ((rd5.t0) rd5.t0.f344539d).h(new n0(str, i16, p3Var, iG1, str2), "MicroMsg.BrandServiceMainCellExposeHelper");
        }
    }

    public final void d(h0 actType) {
        kotlin.jvm.internal.o.g(actType, "actType");
        oh5.g gVar = bk1.v.f16647a;
        if (!((r4) ((oh5.n) bk1.v.f16647a).getValue()).i("ReSortBizMsgRedDotSample", false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandServiceMainCellExposeHelper", "realTimeReport fail, openRedDotSample false", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new m0(actType), "MicroMsg.BrandServiceMainCellExposeHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r34, int r35, int r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.r0.c(java.lang.String, int, int, java.lang.String):void");
    }
}
