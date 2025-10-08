package vz1;

import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import com.tencent.mm.autogen.mmdata.rpt.FavSyncQualityStruct;
import com.tencent.mm.autogen.mmdata.rpt.FavUploadFailReportStruct;
import com.tencent.mm.sdk.platformtools.da;
import java.util.HashSet;

/* loaded from: classes13.dex */
public abstract class r1 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f387431a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f387432b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_quality_report_open, true);

    public static boolean a(String str) {
        if (da.c(str, "favitem", null) != null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavApiUtil", "[checkXmlIllegal] maps = null, xml parse error", null);
        return false;
    }

    public static void b() {
        if (!f387432b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endFavAddReportEnv] needToReport = false, break flow", null);
            return;
        }
        g2 g2Var = g2.f387336a;
        long jD = g2Var.d(1);
        FavAddQualityStruct favAddQualityStructB = g2Var.b();
        if (favAddQualityStructB == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endFavAddReportEnv] session = " + jD + ", struct un find and return", null);
            return;
        }
        favAddQualityStructB.k();
        g2Var.g(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endFavAddReportEnv] session = " + jD + ", finish report", null);
    }

    public static void c() {
        if (!f387432b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endSyncReportEnv] needToReport == false, return", null);
            return;
        }
        g2 g2Var = g2.f387336a;
        long jD = g2Var.d(2);
        FavSyncQualityStruct favSyncQualityStructE = g2Var.e();
        if (favSyncQualityStructE == null || jD == -4369) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endSyncReportEnv] struct == null, session = " + jD + ", return", null);
        }
        int i16 = favSyncQualityStructE.f53477d;
        g2Var.g(2);
        favSyncQualityStructE.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[endSyncReportEnv] scene = " + i16 + ", session = " + jD + ", finish report", null);
    }

    public static String d(String str, int i16) {
        return rj.k.g((str + i16 + System.currentTimeMillis()).getBytes());
    }

    public static void e(long j16, int i16, int i17, boolean z16, int i18) {
        g2 g2Var = g2.f387336a;
        Long l16 = (Long) g2.f387341f.get(Long.valueOf(j16));
        long jLongValue = l16 == null ? -4369L : l16.longValue();
        if (jLongValue == -4369) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavApiUtil", "[reportFavAddQuality] session un find, localId = " + j16, null);
            return;
        }
        FavAddQualityStruct favAddQualityStructA = g2Var.a(jLongValue);
        favAddQualityStructA.f53446t = i18;
        if (z16) {
            favAddQualityStructA.f53447u = 0;
            return;
        }
        favAddQualityStructA.f53447u = -1;
        favAddQualityStructA.f53448v = i16;
        favAddQualityStructA.f53449w = i17;
    }

    public static void f(int i16, int i17, String str) {
        if (f387431a.add(i16 + "_" + i17 + "_" + str)) {
            FavUploadFailReportStruct favUploadFailReportStruct = new FavUploadFailReportStruct();
            if (i17 < 0) {
                favUploadFailReportStruct.f53500d = -i17;
            } else {
                favUploadFailReportStruct.f53500d = i17;
            }
            if (str == null) {
                str = "";
            }
            favUploadFailReportStruct.f53501e = favUploadFailReportStruct.b("ErrorMsg", str, true);
            favUploadFailReportStruct.f53504h = 2L;
            favUploadFailReportStruct.f53503g = i16;
            favUploadFailReportStruct.k();
            favUploadFailReportStruct.o();
        }
    }

    public static void g(String str, int i16, int i17, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[reportFavSyncQualityStepFirst] syncKey = " + str + ", errorType = " + i16 + ", errorCode = " + i17 + ", cost = " + j16 + ", success = " + z16, null);
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        if (z16) {
            favSyncQualityStructE.f53479f = 0;
        } else {
            favSyncQualityStructE.f53479f = -1;
            favSyncQualityStructE.f53480g = i16;
            favSyncQualityStructE.f53481h = i17;
        }
        favSyncQualityStructE.f53483j = j16;
        if (j16 >= 30000) {
            favSyncQualityStructE.f53482i = -1;
        } else {
            favSyncQualityStructE.f53482i = 0;
        }
    }

    public static void h(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[reportFavSyncQualityStepFirst] retrySuccessflully = " + z16 + ", totalRetryCnt = " + i16, null);
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        favSyncQualityStructE.A = z16 ? 1 : 0;
        favSyncQualityStructE.B = i16;
    }

    public static void i(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[reportFavSyncQualityStepFirst] writeDBFailed = " + z16 + ", rewriteCanFix = " + z17, null);
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        favSyncQualityStructE.f53498y = z16 ? 1 : 0;
        favSyncQualityStructE.f53499z = z17 ? 1 : 0;
    }

    public static void j(int i16, int i17, int i18, int i19, long j16, boolean z16) {
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        favSyncQualityStructE.f53491r = i16;
        favSyncQualityStructE.f53492s = i17;
        favSyncQualityStructE.f53484k = -1;
        favSyncQualityStructE.f53490q = j16;
        favSyncQualityStructE.f53486m = i19;
        favSyncQualityStructE.f53485l = i18;
        if (z16) {
            favSyncQualityStructE.f53495v = 1;
        } else {
            favSyncQualityStructE.f53495v = 0;
        }
        if (j16 >= 30000) {
            favSyncQualityStructE.f53489p = -1;
        } else {
            favSyncQualityStructE.f53489p = 0;
        }
    }

    public static void k(int i16, int i17, String str, int i18, long j16, int i19, boolean z16) {
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        if (favSyncQualityStructE == null) {
            return;
        }
        favSyncQualityStructE.f53491r = i16;
        favSyncQualityStructE.f53492s = i17;
        favSyncQualityStructE.f53493t = i18;
        if (i18 == 0) {
            favSyncQualityStructE.f53487n = 0;
        } else {
            favSyncQualityStructE.f53487n = -1;
            favSyncQualityStructE.f53488o = favSyncQualityStructE.b("BatchGetIllegalXmlContent", str, true);
        }
        if (z16) {
            favSyncQualityStructE.f53495v = 1;
        } else {
            favSyncQualityStructE.f53495v = 0;
        }
        favSyncQualityStructE.f53484k = 0;
        favSyncQualityStructE.f53494u = i19;
        favSyncQualityStructE.f53490q = j16;
        if (j16 >= 30000) {
            favSyncQualityStructE.f53489p = -1;
        } else {
            favSyncQualityStructE.f53489p = 0;
        }
    }

    public static void l(String str, int i16, long j16, int i17, int i18) {
        FavSyncQualityStruct favSyncQualityStructE = g2.f387336a.e();
        if (favSyncQualityStructE == null) {
            return;
        }
        favSyncQualityStructE.f53491r = 0;
        favSyncQualityStructE.f53492s = 0;
        favSyncQualityStructE.f53493t = i16;
        if (i16 == 0) {
            favSyncQualityStructE.f53487n = 0;
        } else {
            favSyncQualityStructE.f53487n = -1;
            favSyncQualityStructE.f53488o = favSyncQualityStructE.b("BatchGetIllegalXmlContent", str, true);
        }
        favSyncQualityStructE.f53496w = i17;
        favSyncQualityStructE.f53497x = i18;
        favSyncQualityStructE.f53484k = 0;
        favSyncQualityStructE.f53490q = j16;
        if (j16 >= 30000) {
            favSyncQualityStructE.f53489p = -1;
        } else {
            favSyncQualityStructE.f53489p = 0;
        }
    }

    public static void m(int i16) {
        g2 g2Var = g2.f387336a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[createReportSession] create report session = " + jCurrentTimeMillis, null);
        g2Var.f(2, jCurrentTimeMillis);
        g2Var.e().f53477d = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[startSyncReportEnv] scene = " + i16 + ", session = " + jCurrentTimeMillis, null);
    }
}
