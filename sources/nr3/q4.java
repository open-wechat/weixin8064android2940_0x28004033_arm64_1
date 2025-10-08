package nr3;

import android.util.Log;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class q4 {
    public static List a(List list) {
        List listD;
        SnsMethodCalculate.markStartTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("ConsecutiveAdDataImproveHelper", "deleteConsecutiveAd, cursor==null", null);
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
        if (f()) {
            listD = c(list);
        } else {
            SnsMethodCalculate.markStartTimeMs("isDelConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            SnsMethodCalculate.markEndTimeMs("isDelConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            listD = d(list);
        }
        if (bv3.b0.b(listD)) {
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return list;
        }
        SnsMethodCalculate.markStartTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        if (bv3.b0.b(listD)) {
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        } else {
            HashSet hashSet = new HashSet();
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                long j16 = ((p4) it.next()).f313802b;
                if (j16 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "delete sns id " + pw3.x0.t0(j16), null);
                    hashSet.add(Long.valueOf(j16));
                    bv3.n.c(j16);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 11);
                    mt3.u1.b(22, 1, 105);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                nz3.p pVar = (nz3.p) it5.next();
                if (!pVar.isAd() || !hashSet.contains(Long.valueOf(pVar.G0()))) {
                    arrayList.add(pVar);
                }
            }
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            list = arrayList;
        }
        mt3.u1.a(20, listD.size());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1612L, 30L, listD.size());
        bv3.t0.a(new n4(listD));
        SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        return list;
    }

    public static List b(List list) {
        List listD;
        SnsMethodCalculate.markStartTimeMs("deleteConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("ConsecutiveAdDataImproveHelper", "deleteConsecutiveAd, cursor==null", null);
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
        if (f()) {
            listD = c(list);
        } else {
            SnsMethodCalculate.markStartTimeMs("isDelConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            SnsMethodCalculate.markEndTimeMs("isDelConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            listD = d(list);
        }
        if (bv3.b0.b(listD)) {
            SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            long j16 = ((p4) it.next()).f313802b;
            if (j16 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "delete sns id " + pw3.x0.t0(j16), null);
                arrayList.add(Long.valueOf(j16));
                bv3.n.c(j16);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 11);
                mt3.u1.b(22, 1, 100);
            }
        }
        mt3.u1.a(20, listD.size());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1612L, 30L, listD.size());
        bv3.t0.a(new n4(listD));
        SnsMethodCalculate.markEndTimeMs("deleteConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        return arrayList;
    }

    public static List c(List list) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("filterConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        Object[] objArr = null;
        try {
            if (bv3.b0.b(list)) {
                List list2 = Collections.EMPTY_LIST;
                SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
                return list2;
            }
            ArrayList arrayList = new ArrayList();
            SnsMethodCalculate.markStartTimeMs("getAdFeedGap", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            int iL0 = pw3.l0.l0(iw1.c0.clicfg_timeline_ad_session_min_gap, 1);
            com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "ad session min gap = " + iL0, null);
            int iMax = Math.max(iL0, 1);
            SnsMethodCalculate.markEndTimeMs("getAdFeedGap", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            int i17 = 0;
            if (g()) {
                i16 = 0;
                while (i16 < list.size()) {
                    nz3.p pVar = (nz3.p) list.get(i16);
                    if (!pVar.isAd()) {
                        break;
                    }
                    SnsInfo snsInfoG1 = pVar.g1();
                    AdSnsInfo adSnsInfo = snsInfoG1.getAdSnsInfo();
                    if (adSnsInfo == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "filterConsecutiveAdByPriority, current adSnsInfo is null", null);
                        pw3.d0.a("ad_pull_session", "curAdSnsInfo is null", i17, i17, pw3.x0.t0(snsInfoG1.field_snsId));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "delete first ad, snsId = " + pw3.x0.t0(snsInfoG1.field_snsId), null);
                        arrayList.add(new p4(adSnsInfo, 9, 29));
                    }
                    i16++;
                    i17 = 0;
                }
            } else {
                i16 = 0;
            }
            AdSnsInfo adSnsInfo2 = null;
            int i18 = 0;
            while (i16 < list.size()) {
                nz3.p pVar2 = (nz3.p) list.get(i16);
                if (pVar2.isAd()) {
                    SnsInfo snsInfoG12 = pVar2.g1();
                    AdSnsInfo adSnsInfo3 = snsInfoG12.getAdSnsInfo();
                    if (adSnsInfo3 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "filterConsecutiveAdByPriority, current adSnsInfo is null", objArr);
                        pw3.d0.a("ad_pull_session", "curAdSnsInfo is null", 0, 0, pw3.x0.t0(snsInfoG12.field_snsId));
                    } else if (adSnsInfo2 == null || i18 >= iMax) {
                        adSnsInfo2 = adSnsInfo3;
                        i18 = 0;
                    } else {
                        int i19 = adSnsInfo3.getAdXml().adPriority;
                        int i26 = adSnsInfo2.getAdXml().adPriority;
                        if (i19 > i26) {
                            arrayList.add(new p4(adSnsInfo2, 8, 26));
                        } else if (i19 < i26) {
                            arrayList.add(new p4(adSnsInfo3, 8, 26));
                        } else if (adSnsInfo3.field_createAdTime < adSnsInfo2.field_createAdTime) {
                            arrayList.add(new p4(adSnsInfo3, 8, 27));
                        } else {
                            arrayList.add(new p4(adSnsInfo2, 8, 27));
                        }
                        adSnsInfo2 = adSnsInfo3;
                        i18 = 0;
                    }
                } else {
                    i18++;
                }
                i16++;
                objArr = null;
            }
            if (h()) {
                nz3.p pVar3 = (nz3.p) list.get(list.size() - 1);
                if (pVar3.isAd()) {
                    AdSnsInfo adSnsInfo4 = pVar3.g1().getAdSnsInfo();
                    if (adSnsInfo4 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "delete last ad, snsId = " + pw3.x0.t0(adSnsInfo4.field_snsId), null);
                        arrayList.add(new p4(pVar3.g1().getAdSnsInfo(), 9, 28));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "filterConsecutiveAdByPriority, current adSnsInfo is null", null);
                        pw3.d0.a("ad_pull_session", "curAdSnsInfo is null", 0, 0, pw3.x0.t0(pVar3.g1().field_snsId));
                    }
                }
            }
            j(arrayList);
            SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return arrayList;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "filterConsecutiveAdByPriority, exp=" + th6.toString(), null);
            pw3.p.c("filterConsecutiveAdByPriority error", th6);
            List list3 = Collections.EMPTY_LIST;
            SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return list3;
        }
    }

    public static List d(List list) {
        SnsMethodCalculate.markStartTimeMs("filterConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int i16 = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                nz3.p pVar = (nz3.p) list.get(i17);
                long jG0 = pVar.G0();
                if (pVar.isAd()) {
                    arrayList.add(new o4(i16, jG0));
                }
                i16++;
            }
            if (arrayList.size() < 2) {
                SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
                return null;
            }
            List listE = e(arrayList);
            SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return listE;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "filterConsecutiveAdByTime, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("filterConsecutiveAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
    }

    public static List e(List list) {
        SnsMethodCalculate.markStartTimeMs("getDelAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        o4 o4Var = null;
        for (int i16 = 0; i16 < list.size(); i16++) {
            o4 o4Var2 = (o4) list.get(i16);
            AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(o4Var2.f313788b);
            long j16 = o4Var2.f313788b;
            String strT0 = pw3.x0.t0(j16);
            if (adSnsInfoX0 != null) {
                o4Var2.f313789c = adSnsInfoX0.field_createAdTime;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "getDelAdByTime, no ad, snsId=" + strT0, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "getDelAdByTime, snsId=" + strT0 + ", idx=" + o4Var2.f313787a + ", time=" + o4Var2.f313789c, null);
            if (o4Var == null || o4Var2.f313787a - o4Var.f313787a != 1) {
                o4Var = o4Var2;
            } else if (o4Var2.f313789c > o4Var.f313789c) {
                arrayList.add(new p4(0L, o4Var.f313788b));
                o4Var = o4Var2;
            } else {
                arrayList.add(new p4(0L, j16));
                o4Var.f313787a = o4Var2.f313787a;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "getDelAdByTime, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", adCount=" + list.size() + ", delCount=" + arrayList.size(), null);
        SnsMethodCalculate.markEndTimeMs("getDelAdByTime", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        return arrayList;
    }

    public static boolean f() {
        SnsMethodCalculate.markStartTimeMs("isDelConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        boolean z16 = false;
        if (pw3.l0.l0(iw1.c0.clicfg_ad_disable_delete_consecutive_ad_by_priority, 0) == 0) {
            SnsMethodCalculate.markStartTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            SnsMethodCalculate.markStartTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
            boolean zB3 = tr3.f.B3();
            SnsMethodCalculate.markEndTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion");
            SnsMethodCalculate.markEndTimeMs("isEnablePullSession", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            if (zB3) {
                z16 = true;
            }
        }
        if (!z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2097, 25);
        }
        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "isDelConsecutiveAdByPriority = " + z16, null);
        SnsMethodCalculate.markEndTimeMs("isDelConsecutiveAdByPriority", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g() {
        /*
            java.lang.String r0 = "isEnableDeleteFirstAd"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            iw1.c0 r2 = iw1.c0.clicfg_ad_enable_delete_first
            r3 = 0
            int r2 = pw3.l0.l0(r2, r3)
            r4 = 1
            if (r2 == r4) goto L3c
            java.lang.String r2 = "isEnableDeleteAdAfterLoadPage"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r5)
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r6)
            java.lang.String r7 = "access$getSIsEnableDeleteAdAfterLoadPage$cp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r5)
            boolean r8 = tr3.f.f366747n
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r5)
            if (r8 == 0) goto L33
            boolean r7 = tr3.f.B3()
            if (r7 == 0) goto L33
            r7 = r4
            goto L34
        L33:
            r7 = r3
        L34:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r5)
            if (r7 == 0) goto L3d
        L3c:
            r3 = r4
        L3d:
            if (r3 == 0) goto L48
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 2097(0x831, float:2.939E-42)
            r5 = 30
            r2.y(r4, r5)
        L48:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "isEnableDeleteFirstAd = "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4 = 0
            java.lang.String r5 = "ConsecutiveAdDataImproveHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.q4.g():boolean");
    }

    public static boolean h() {
        SnsMethodCalculate.markStartTimeMs("isEnableDeleteLastAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        boolean z16 = pw3.l0.l0(iw1.c0.clicfg_ad_enable_delete_last, 0) == 1;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2097, 31);
        }
        com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "isEnableDeleteLastAd = " + z16, null);
        SnsMethodCalculate.markEndTimeMs("isEnableDeleteLastAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        return z16;
    }

    public static List i(List list) {
        SnsMethodCalculate.markStartTimeMs("removeConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        try {
            SnsMethodCalculate.markStartTimeMs("isFilterValue", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            pw3.l0.a0();
            SnsMethodCalculate.markEndTimeMs("isFilterValue", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            List listB = b(list);
            SnsMethodCalculate.markEndTimeMs("removeConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return listB;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ConsecutiveAdDataImproveHelper", "there is something wrong in removeConsecutiveAd: " + Log.getStackTraceString(th6), null);
            pw3.d0.a("filter_ad_exp", "", 0, 0, "");
            SnsMethodCalculate.markEndTimeMs("removeConsecutiveAdWithReturn", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return null;
        }
    }

    public static void j(List list) {
        String str;
        SnsMethodCalculate.markStartTimeMs("reportPriorityDeleteRecordData", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
        if (bv3.b0.b(list)) {
            SnsMethodCalculate.markEndTimeMs("reportPriorityDeleteRecordData", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
            return;
        }
        v5 v5VarB = v5.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p4 p4Var = (p4) it.next();
            if (p4Var.f313802b != 0 && (str = p4Var.f313803c) != null) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                int i16 = p4Var.f313805e;
                g0Var.y(2097, i16);
                long j16 = p4Var.f313802b;
                String strT0 = pw3.x0.t0(j16);
                int i17 = p4Var.f313804d;
                v5VarB.a(str, strT0, i17, 0);
                com.tencent.mm.sdk.platformtools.m2.j("ConsecutiveAdDataImproveHelper", "delete ad by priority, snsid = " + pw3.x0.t0(j16) + ", deleteType = " + i17 + ", reportKey = " + i16, null);
                if (i17 == 9) {
                    pw3.d0.a("ad_pull_session", "delete first or last ad", i16, 0, "");
                }
            }
        }
        v5VarB.c();
        SnsMethodCalculate.markEndTimeMs("reportPriorityDeleteRecordData", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataImproveHelper");
    }
}
