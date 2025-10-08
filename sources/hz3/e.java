package hz3;

import android.app.Activity;
import bv4.n0;
import by1.g;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import dz0.l8;
import dz0.w6;
import iw1.f0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import pp2.f5;
import pw3.x0;
import rg0.j1;
import y00.p0;
import y00.q0;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: f */
    public static a f265868f;

    /* renamed from: g */
    public static boolean f265869g;

    /* renamed from: h */
    public static boolean f265870h;

    /* renamed from: k */
    public static boolean f265873k;

    /* renamed from: a */
    public static final e f265863a = new e();

    /* renamed from: b */
    public static final r4 f265864b = r4.G();

    /* renamed from: c */
    public static long f265865c = -1;

    /* renamed from: d */
    public static long f265866d = -1;

    /* renamed from: e */
    public static final ArrayList f265867e = new ArrayList();

    /* renamed from: i */
    public static String f265871i = "";

    /* renamed from: j */
    public static final HashSet f265872j = new HashSet();

    public final void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("addReasonData", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        f265867e.add(new a(f265866d, 0, 0, null, i16, null, null, 0, 238, null));
        SnsMethodCalculate.markEndTimeMs("addReasonData", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final long b() {
        SnsMethodCalculate.markStartTimeMs("finderExposeInterval", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        long integer = ((l8) ((q0) n0.c(q0.class))).Fa().getInteger(9) * 1000;
        m2.j("MicroMsg.FinderTierManager", "finderExposeInterval interval:" + integer, null);
        SnsMethodCalculate.markEndTimeMs("finderExposeInterval", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        return integer;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getReqPositionOffset", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        String str = z.f182616a;
        int iMa = ((l8) ((q0) n0.c(q0.class))).Ma();
        m2.j("MicroMsg.FinderTierManager", "getReqPositionOffset offset:" + iMa, null);
        SnsMethodCalculate.markEndTimeMs("getReqPositionOffset", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        return iMa;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getUpdateCountLimit", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        l8 l8Var = (l8) ((q0) n0.c(q0.class));
        l8Var.getClass();
        int integer = ((Number) a20.f118939a.r0().p()).intValue() > 0 ? 1 : l8Var.Fa().getInteger(4);
        m2.j("MicroMsg.FinderTierManager", "getUpdateCountLimit limit:" + integer, null);
        SnsMethodCalculate.markEndTimeMs("getUpdateCountLimit", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        return integer;
    }

    public final void e(Activity activity, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("registerPageReport", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        o.g(activity, "activity");
        f265867e.clear();
        f265869g = false;
        f265870h = false;
        f265871i = "";
        if (z16) {
            long j16 = f265866d;
            f265868f = j16 == -1 ? new a(System.currentTimeMillis(), 0, 0, null, 10, null, null, 0, 238, null) : new a(j16, 0, 0, null, 2, null, null, 0, 238, null);
        }
        String stringExtra = activity.getIntent().getStringExtra("new_feed_id");
        String str = stringExtra != null ? stringExtra : "";
        kq1.a aVar = (kq1.a) ((kq1.a) ((kq1.a) ((v) n0.c(v.class))).ae(activity, 32, 28630)).Ld(activity, qq1.c.SnsTimeLineUI);
        aVar.Xd(activity, c1.j(new l("enter_publishid", str), new l("is_cached_page", Integer.valueOf(l4.cb().c() ? 1 : 0)), new l("timeline_session_id", ((g) ((f0) n0.c(f0.class))).sa())));
        aVar.da(activity, c.f265861a);
        SnsMethodCalculate.markEndTimeMs("registerPageReport", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void f(long j16) {
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        f265872j.clear();
        f265873k = false;
        f265864b.y("FinderTierManager.UI_KEY", j16);
        m2.j("MicroMsg.FinderTierManager", "release snsId:" + x0.t0(j16), null);
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void g(String reason) {
        SnsMethodCalculate.markStartTimeMs("removeFinderTier", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        o.g(reason, "reason");
        f265865c = -1L;
        f265866d = -1L;
        h(reason);
        m2.j("MicroMsg.FinderTierManager", "removeFinderTierId", null);
        SnsMethodCalculate.markEndTimeMs("removeFinderTier", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void h(String str) {
        SnsMethodCalculate.markStartTimeMs("showDebugDialog", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        if (j1.u().d().r(y2.USERINFO_SNS_FINDER_TIER_DIALOG_INT_SYNC, 0) == 2) {
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g("\u9519\u8bef\u7801\uff1a" + str);
            r1Var.m(R.string.yq);
            r1Var.l(d.f265862a);
            r1Var.o();
        }
        SnsMethodCalculate.markEndTimeMs("showDebugDialog", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("triggerFetchSnsDeliveryBubbleSync", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        q0 q0Var = (q0) n0.c(q0.class);
        SnsMethodCalculate.markStartTimeMs("finderSyncTimeCheck", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        r4 r4Var = f265864b;
        long jCurrentTimeMillis = System.currentTimeMillis() - r4Var.p("MicroMsg.FinderTierManager", 0L);
        SnsMethodCalculate.markStartTimeMs("getFinderSyncInterval", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        ((l8) ((q0) n0.c(q0.class))).getClass();
        long integer = (((Number) a20.f118939a.r0().p()).intValue() > 0 ? 30 : r2.Fa().getInteger(1)) * 1000;
        m2.j("MicroMsg.FinderTierManager", "getFinderSyncInterval interval:" + integer, null);
        SnsMethodCalculate.markEndTimeMs("getFinderSyncInterval", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        boolean z16 = jCurrentTimeMillis >= integer;
        SnsMethodCalculate.markEndTimeMs("finderSyncTimeCheck", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        if (z16) {
            m2.j("MicroMsg.FinderTierManager", "triggerFetchSnsDeliveryBubbleSync", null);
            r4Var.y("MicroMsg.FinderTierManager", System.currentTimeMillis());
            l8 l8Var = (l8) q0Var;
            l8Var.getClass();
            m2.j("Finder.SnsDeliveryBubbleService", "[disposeSnsDeliveryRedDotCtrlInfo] ...", null);
            ((w6) ((f5) n0.c(f5.class))).ke().Q("FinderSnsDeliveryEntrance");
            l8Var.getClass();
            m2.j("Finder.SnsDeliveryBubbleService", "[triggerFetchSnsDeliveryBubbleSync] doSync...", null);
            ((w6) ((f5) n0.c(f5.class))).N.e(12288, 21);
        } else {
            m2.e("MicroMsg.FinderTierManager", "finder sync fail for time check", null);
            a aVar = f265868f;
            if (aVar != null) {
                aVar.b(7);
            }
        }
        SnsMethodCalculate.markEndTimeMs("triggerFetchSnsDeliveryBubbleSync", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void j(LinkedList list, long j16) {
        SnsMethodCalculate.markStartTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        o.g(list, "list");
        k();
        SnsMethodCalculate.markStartTimeMs("serverConfigEnable", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        r4 r4Var = f265864b;
        int iN = r4Var.n("FinderTierManager.SERVER_KEY", 0);
        m2.j("MicroMsg.FinderTierManager", "serverConfigEnable value:" + iN, null);
        boolean z16 = iN == 0;
        SnsMethodCalculate.markEndTimeMs("serverConfigEnable", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("finderConfigEnable", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            String str = z.f182616a;
            l8 l8Var = (l8) ((q0) n0.c(q0.class));
            l8Var.getClass();
            boolean z17 = ((Number) a20.f118939a.r0().p()).intValue() > 0 || l8Var.Fa().getInteger(0) == 1;
            m2.j("MicroMsg.FinderTierManager", "finderConfigEnable enable:" + z17, null);
            SnsMethodCalculate.markEndTimeMs("finderConfigEnable", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            if (z17) {
                if (list.isEmpty()) {
                    m2.s("MicroMsg.FinderTierManager", "null list", null);
                    f265868f = new a(System.currentTimeMillis(), 0, 0, null, 5, null, null, 0, 238, null);
                    g("5:\u62c9\u5230\u7684\u65b0 feeds \u5c0f\u4e8e " + d() + " \u503c");
                    SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - r4Var.p("FinderTierManager.EXPOSE_KEY", 0L);
                if (jCurrentTimeMillis <= b()) {
                    m2.s("MicroMsg.FinderTierManager", "expose interval disable:" + jCurrentTimeMillis, null);
                    f265868f = new a(System.currentTimeMillis(), 0, 0, null, 11, null, null, 0, 238, null);
                    g("11:\u66dd\u5149\u9891\u63a7\u9650\u5236(" + jCurrentTimeMillis + '<' + b() + ')');
                    SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                    return;
                }
                Iterator it = list.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else {
                        if (((SnsObject) it.next()).Id == j16) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                int size = i16 >= 0 ? i16 : list.size();
                if (size < d()) {
                    long jP = r4Var.p("FinderTierManager.UI_KEY", -1L);
                    m2.s("MicroMsg.FinderTierManager", "new feed count limit:" + size + " uiKey:" + x0.t0(jP) + " indicator:" + x0.t0(j16), null);
                    if (jP != -1 && j16 != jP) {
                        m2.j("MicroMsg.FinderTierManager", "do retry", null);
                        r4Var.y("FinderTierManager.UI_KEY", -1L);
                        j(list, jP);
                        SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                        return;
                    }
                    f265868f = new a(System.currentTimeMillis(), 0, 0, null, 5, null, null, 0, 238, null);
                    g("5:\u62c9\u5230\u7684\u65b0 feeds \u5c0f\u4e8e " + d() + " \u503c");
                    SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                    return;
                }
                r4Var.x("FinderTierManager.SHOW_ID", 0);
                int iC = i16 > 0 ? i16 - c() : (list.size() - c()) - 1;
                f265868f = new a(f265866d, 0, 0, null, 0, null, null, 0, 254, null);
                if (iC <= 0 || list.isEmpty()) {
                    f265865c = -1L;
                    a aVar = f265868f;
                    if (aVar != null) {
                        aVar.b(2);
                    }
                    i();
                } else {
                    long j17 = ((SnsObject) list.get(iC)).Id;
                    f265865c = j17;
                    if (j17 <= j16) {
                        m2.e("MicroMsg.FinderTierManager", "requestTierId:" + x0.t0(f265865c) + " <= finderTierId:" + x0.t0(f265866d), null);
                    }
                    if (f265872j.contains(Long.valueOf(f265865c))) {
                        i();
                        a aVar2 = f265868f;
                        if (aVar2 != null) {
                            aVar2.b(2);
                        }
                    }
                }
                a aVar3 = f265868f;
                if (aVar3 != null) {
                    SnsMethodCalculate.markStartTimeMs("setIndicator", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                    aVar3.f265848a = j16;
                    SnsMethodCalculate.markEndTimeMs("setIndicator", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                }
                f265866d = j16;
                m2.j("MicroMsg.FinderTierManager", "update count:" + size + " requestTierId:" + x0.t0(f265865c) + " finderTierId:" + x0.t0(f265866d), null);
                SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
                return;
            }
        }
        m2.s("MicroMsg.FinderTierManager", "server disable", null);
        g("0:\u603b\u5f00\u5173 \u5173\u95ed");
        f265868f = new a(System.currentTimeMillis(), 0, 0, null, 0, null, null, 0, 238, null);
        SnsMethodCalculate.markEndTimeMs("updateFinderTierId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }

    public final void k() {
        a aVar;
        SnsMethodCalculate.markStartTimeMs("updateReportPageFeedId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        ra raVarKa = ((l8) ((q0) n0.c(q0.class))).Ka();
        lf0.g gVarIa = ((l8) ((q0) n0.c(q0.class))).Ia(new p0(0, null, raVarKa, null, 8, null));
        a aVar2 = f265868f;
        if (aVar2 != null) {
            String strOptString = gVarIa.optString("next_page_feedid");
            if (strOptString == null) {
                strOptString = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNextPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            aVar2.f265851d = strOptString;
            SnsMethodCalculate.markEndTimeMs("setNextPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        }
        a aVar3 = f265868f;
        if (aVar3 != null) {
            String strOptString2 = gVarIa.optString("show_username");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setShow_username", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            aVar3.f265853f = strOptString2;
            SnsMethodCalculate.markEndTimeMs("setShow_username", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        }
        a aVar4 = f265868f;
        boolean z16 = false;
        if (aVar4 != null) {
            int iOptInt = gVarIa.optInt("contenttype", 0);
            SnsMethodCalculate.markStartTimeMs("setContent_type", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            aVar4.f265855h = iOptInt;
            SnsMethodCalculate.markEndTimeMs("setContent_type", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        }
        a aVar5 = f265868f;
        if (aVar5 != null) {
            String strOptString3 = gVarIa.optString("tips_uuid");
            String str = strOptString3 != null ? strOptString3 : "";
            SnsMethodCalculate.markStartTimeMs("setTips_uuid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            aVar5.f265854g = str;
            SnsMethodCalculate.markEndTimeMs("setTips_uuid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
        }
        if (raVarKa == null) {
            a aVar6 = f265868f;
            if (aVar6 != null) {
                aVar6.b(9);
            }
        } else {
            a aVar7 = f265868f;
            if (aVar7 != null) {
                SnsMethodCalculate.markStartTimeMs("getFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                int i16 = aVar7.f265852e;
                SnsMethodCalculate.markEndTimeMs("getFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                if (i16 == 6) {
                    z16 = true;
                }
            }
            if (z16 && (aVar = f265868f) != null) {
                aVar.b(2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateReportPageFeedId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
    }
}
