package mu3;

import android.content.Intent;
import android.text.TextUtils;
import android.util.ArrayMap;
import bv3.b0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.l;
import com.tencent.mm.plugin.sns.storage.m;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mx3.z0;
import pw3.l0;
import pw3.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public class a implements h {

    /* renamed from: a */
    public pw3.i f307124a;

    /* renamed from: b */
    public SnsInfo f307125b;

    /* renamed from: c */
    public int f307126c = 0;

    /* renamed from: d */
    public String f307127d = "zh_CN";

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a() {
        /*
            java.lang.String r0 = "FeedbackDataSupplier"
            java.lang.String r1 = "enableOpenPersonalizedAd called"
            java.lang.String r2 = "enableOpenPersonalizedAd"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.d0 r7 = iw1.d0.clicfg_sns_ad_enable_open_personalize_in_feedback_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "enableOpenPersonalizedAd, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: mu3.a.a():boolean");
    }

    public final int b() {
        pw3.h hVar;
        ADInfo aDInfo;
        SnsMethodCalculate.markStartTimeMs("getAdDelayDay", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        pw3.i iVar = this.f307124a;
        if (iVar == null || (hVar = iVar.f331485a) == null || (aDInfo = hVar.f331473b) == null) {
            m2.e("FeedbackDataSupplier", "the data tag is null!", null);
        } else {
            com.tencent.mm.plugin.sns.storage.d dVar = aDInfo.adUnlikeInfo;
            if (dVar != null) {
                int i16 = dVar.f156237a;
                SnsMethodCalculate.markEndTimeMs("getAdDelayDay", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                return i16;
            }
            m2.e("FeedbackDataSupplier", "the adUnlikeInfo is null in data tag!", null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdDelayDay", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return 7;
    }

    public final ADInfo c() {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        pw3.i iVar = this.f307124a;
        SnsInfo snsInfo = this.f307125b;
        if (iVar == null) {
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return null;
        }
        pw3.h hVar = iVar.f331485a;
        ADInfo adInfo = hVar != null ? hVar.f331473b : null;
        if (snsInfo != null) {
            adInfo = snsInfo.getAdInfo(this.f307126c);
        }
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return adInfo;
    }

    public final ADXml d() {
        pw3.h hVar;
        SnsMethodCalculate.markStartTimeMs("getAdXml", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        pw3.i iVar = this.f307124a;
        SnsInfo snsInfo = this.f307125b;
        ADXml adXml = (iVar == null || (hVar = iVar.f331485a) == null) ? null : hVar.f331472a;
        if (adXml == null && snsInfo != null) {
            adXml = snsInfo.getAdXml();
        }
        SnsMethodCalculate.markEndTimeMs("getAdXml", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return adXml;
    }

    public Intent e() {
        SnsMethodCalculate.markStartTimeMs("getComplaintIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        try {
            Intent intentG = g();
            if (intentG != null) {
                intentG.putExtra("complaint_weapp", true);
                SnsMethodCalculate.markEndTimeMs("getComplaintIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                return intentG;
            }
            Intent intentF = f();
            SnsMethodCalculate.markEndTimeMs("getComplaintIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return intentF;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("getComplaintIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return null;
        }
    }

    public final Intent f() {
        l lVar;
        SnsMethodCalculate.markStartTimeMs("getComplaintNormalIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        SnsMethodCalculate.markStartTimeMs("getComplaintUrl", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ADXml aDXmlD = d();
        String strD = "";
        if (aDXmlD == null || (lVar = aDXmlD.adFeedbackInfo) == null) {
            m2.e("FeedbackDataSupplier", "there is no feedback info!!!", null);
        } else {
            List list = lVar.f156313a;
            if (b0.b(list)) {
                m2.e("FeedbackDataSupplier", "there is no feedback item!", null);
                SnsMethodCalculate.markEndTimeMs("getComplaintUrl", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                SnsInfo snsInfo = this.f307125b;
                if (!TextUtils.isEmpty(strD) || snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("getComplaintNormalIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                    return null;
                }
                try {
                    strD = z0.d(strD, String.format("snsid=%s", snsInfo.getTimeLine().Id), String.format("aid=%s", snsInfo.getAid()), String.format("traceid=%s", snsInfo.getTraceid()), String.format("uin=%s", j1.b().j()));
                } catch (Exception unused) {
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", strD);
                intent.putExtra("useJs", true);
                intent.putExtra("KPublisherId", "sns_" + x0.t0(snsInfo.field_snsId));
                intent.putExtra("pre_username", snsInfo.field_userName);
                intent.putExtra("prePublishId", "sns_" + x0.t0(snsInfo.field_snsId));
                intent.putExtra("preUsername", snsInfo.field_userName);
                SnsMethodCalculate.markEndTimeMs("getComplaintNormalIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                return intent;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m mVar = (m) it.next();
                if (mVar != null && !TextUtils.isEmpty(mVar.f156319d)) {
                    strD = mVar.f156319d;
                    break;
                }
            }
            if (TextUtils.isEmpty(strD)) {
                m2.e("FeedbackDataSupplier", "there is feedback item, but no url!!!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getComplaintUrl", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        SnsInfo snsInfo2 = this.f307125b;
        if (TextUtils.isEmpty(strD)) {
        }
        SnsMethodCalculate.markEndTimeMs("getComplaintNormalIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return null;
    }

    public final Intent g() {
        SnsMethodCalculate.markStartTimeMs("getComplaintWeAppIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ADXml aDXmlD = d();
        ADInfo aDInfoC = c();
        SnsInfo snsInfo = this.f307125b;
        if (aDXmlD == null || TextUtils.isEmpty(aDXmlD.feedbackWeAppUsername) || TextUtils.isEmpty(aDXmlD.feedbackWeAppPath) || snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getComplaintWeAppIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return null;
        }
        String strV = x0.V(snsInfo);
        String aid = snsInfo.getAid();
        boolean z16 = x8.f182599a;
        if (aid == null) {
            aid = "";
        }
        String traceid = snsInfo.getTraceid();
        if (traceid == null) {
            traceid = "";
        }
        String strJ = j1.b().j();
        if (strJ == null) {
            strJ = "";
        }
        Intent intent = new Intent();
        String strC = aDXmlD.feedbackWeAppPath;
        String str = aDInfoC != null ? aDInfoC.uxInfo : "";
        intent.putExtra("appUserName", aDXmlD.feedbackWeAppUsername);
        z0.c(strC, "snsid=" + strV, "aid=".concat(aid), "traceid=".concat(traceid), "uin=".concat(strJ));
        if (aDInfoC != null) {
            strC = l0.c(strC, aDInfoC.addClickTimeToWeAppPath);
        }
        intent.putExtra("appPagePath", strC);
        intent.putExtra("aId", aid);
        intent.putExtra("sceneNote", strV + ":" + str + ":" + l4.lb() + ":" + System.currentTimeMillis());
        intent.putExtra("uxInfo", str);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f307126c == 0 ? 1045 : 1046);
        SnsMethodCalculate.markEndTimeMs("getComplaintWeAppIntent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return intent;
    }

    public Map h(String str) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ArrayMap arrayMap = new ArrayMap();
        try {
            if ("ad_delay_interval_day".equals(str)) {
                arrayMap.put(str, Integer.valueOf(b()));
            } else if ("reason_list".equals(str)) {
                arrayMap.put(str, l());
            } else if ("expand_title".equals(str)) {
                arrayMap.put(str, i());
            } else if ("special_prompt".equals(str)) {
                arrayMap.put(str, m());
            } else if ("is_special".equals(str)) {
                SnsMethodCalculate.markStartTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                ADInfo aDInfoC = c();
                SnsMethodCalculate.markStartTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                if (aDInfoC != null) {
                    z16 = aDInfoC.forbidClick;
                    SnsMethodCalculate.markEndTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                arrayMap.put(str, Boolean.valueOf(z16));
            } else if ("unlike_tag".equals(str)) {
                pw3.i iVar = this.f307124a;
                if (iVar != null) {
                    arrayMap.put(str, iVar);
                }
            } else if ("complaint_content".equals(str)) {
                SnsMethodCalculate.markStartTimeMs("getComplaintContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                ADXml aDXmlD = d();
                String str2 = "";
                if (aDXmlD == null || TextUtils.isEmpty(aDXmlD.feedbackWording)) {
                    SnsMethodCalculate.markEndTimeMs("getComplaintContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                } else {
                    str2 = aDXmlD.feedbackWording;
                    SnsMethodCalculate.markEndTimeMs("getComplaintContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                }
                arrayMap.put(str, str2);
            }
        } catch (Throwable unused) {
            m2.s("FeedbackDataSupplier", "there is something wrong in getData. the key is " + str, null);
        }
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return arrayMap;
    }

    public final String i() {
        SnsMethodCalculate.markStartTimeMs("getExpandInsideTitle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ADXml aDXmlD = d();
        if (aDXmlD == null) {
            m2.s("FeedbackDataSupplier", "the ad xml is null in data", null);
            SnsMethodCalculate.markEndTimeMs("getExpandInsideTitle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return "";
        }
        if ("zh_CN".equals(this.f307127d)) {
            String str = aDXmlD.expandInsideTitle_cn;
            SnsMethodCalculate.markEndTimeMs("getExpandInsideTitle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return str;
        }
        if ("zh_TW".equals(this.f307127d) || "zh_HK".equals(this.f307127d)) {
            String str2 = aDXmlD.expandInsideTitle_tw;
            SnsMethodCalculate.markEndTimeMs("getExpandInsideTitle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return str2;
        }
        String str3 = aDXmlD.expandInsideTitle_en;
        SnsMethodCalculate.markEndTimeMs("getExpandInsideTitle", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return str3;
    }

    public q2 j(int i16) {
        SnsMethodCalculate.markStartTimeMs("getNetSceneSnsObjectOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        SnsInfo snsInfo = this.f307125b;
        pw3.i iVar = this.f307124a;
        if (snsInfo == null || iVar == null) {
            SnsMethodCalculate.markEndTimeMs("getNetSceneSnsObjectOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return null;
        }
        com.tencent.mm.plugin.sns.storage.c cVar = new com.tencent.mm.plugin.sns.storage.c();
        cVar.f156231e = 1;
        LinkedList linkedList = cVar.f156232f;
        if (i16 == 0) {
            linkedList.add(101);
        } else {
            linkedList.add(0);
        }
        cVar.f156233g = iVar.f331489e;
        if (i16 == 0) {
            cVar.f156234h = 0L;
        } else {
            cVar.f156234h = System.currentTimeMillis();
        }
        q2 q2Var = new q2(snsInfo.field_snsId, 8, cVar);
        SnsMethodCalculate.markEndTimeMs("getNetSceneSnsObjectOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return q2Var;
    }

    public q2 k(Set set) {
        SnsMethodCalculate.markStartTimeMs("getNoInterestingReasonNetSceneOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ADInfo aDInfoC = c();
        SnsInfo snsInfo = this.f307125b;
        pw3.i iVar = this.f307124a;
        if (iVar == null || snsInfo == null || aDInfoC == null || aDInfoC.adUnlikeInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getNoInterestingReasonNetSceneOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            return null;
        }
        LinkedList linkedList = new LinkedList();
        List<com.tencent.mm.plugin.sns.storage.c> listA = aDInfoC.adUnlikeInfo.a();
        if (b0.e(listA)) {
            for (com.tencent.mm.plugin.sns.storage.c cVar : listA) {
                if (cVar != null && set.contains(Integer.valueOf(cVar.f156230d))) {
                    linkedList.add(Integer.valueOf(cVar.f156230d));
                }
            }
        }
        if (b0.b(linkedList)) {
            linkedList.add(10006);
        }
        com.tencent.mm.plugin.sns.storage.c cVar2 = new com.tencent.mm.plugin.sns.storage.c();
        cVar2.f156231e = linkedList.size();
        cVar2.f156232f.addAll(linkedList);
        cVar2.f156233g = iVar.f331489e;
        cVar2.f156234h = System.currentTimeMillis();
        q2 q2Var = new q2(snsInfo.field_snsId, 8, cVar2);
        SnsMethodCalculate.markEndTimeMs("getNoInterestingReasonNetSceneOp", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return q2Var;
    }

    public final List l() {
        com.tencent.mm.plugin.sns.storage.d dVar;
        String str;
        SnsMethodCalculate.markStartTimeMs("getReasons", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ArrayList arrayList = new ArrayList();
        ADInfo aDInfoC = c();
        if (aDInfoC != null && (dVar = aDInfoC.adUnlikeInfo) != null) {
            List<com.tencent.mm.plugin.sns.storage.c> listA = dVar.a();
            if (b0.e(listA)) {
                for (com.tencent.mm.plugin.sns.storage.c cVar : listA) {
                    int i16 = cVar.f156230d;
                    if (i16 != 10006) {
                        SnsMethodCalculate.markStartTimeMs("getLocalReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                        if ("zh_CN".equals(this.f307127d)) {
                            SnsMethodCalculate.markEndTimeMs("getLocalReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                            str = cVar.f156227a;
                        } else if ("zh_HK".equals(this.f307127d) || "zh_TW".equals(this.f307127d)) {
                            SnsMethodCalculate.markEndTimeMs("getLocalReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                            str = cVar.f156228b;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("getLocalReason", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                            str = cVar.f156229c;
                        }
                        arrayList.add(new nu3.c(i16, str));
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getReasons", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return arrayList;
    }

    public final String m() {
        SnsMethodCalculate.markStartTimeMs("getSpecialData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        ADInfo aDInfoC = c();
        String strI = (aDInfoC == null || aDInfoC.adUnlikeInfo == null) ? "" : "zh_CN".equals(this.f307127d) ? aDInfoC.adUnlikeInfo.f156240d : ("zh_HK".equals(this.f307127d) || "zh_TW".equals(this.f307127d)) ? aDInfoC.adUnlikeInfo.f156241e : aDInfoC.adUnlikeInfo.f156242f;
        if (TextUtils.isEmpty(strI)) {
            strI = i();
        }
        SnsMethodCalculate.markEndTimeMs("getSpecialData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return strI;
    }

    public g n() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getUIModel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        g gVar = new g();
        gVar.f307160b = e.a(c());
        SnsMethodCalculate.markStartTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        boolean z17 = false;
        try {
            ADInfo aDInfoC = c();
            SnsMethodCalculate.markStartTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            if (aDInfoC != null) {
                z16 = aDInfoC.isPersonalizedAdClose;
                SnsMethodCalculate.markEndTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            } else {
                SnsMethodCalculate.markEndTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            z16 = false;
        }
        if (z16 && a() && !x8.K0(gVar.f307160b)) {
            z17 = true;
        }
        gVar.f307159a = z17;
        SnsMethodCalculate.markEndTimeMs("getUIModel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        return gVar;
    }

    public void o(pw3.i iVar, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("updateData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
        try {
            this.f307124a = iVar;
            if (snsInfo != null) {
                this.f307125b = snsInfo;
            } else if (iVar != null) {
                this.f307125b = l4.ic().J1(iVar.f331487c);
            }
            this.f307127d = k2.f(a3.f181960a);
        } catch (Throwable unused) {
            m2.s("FeedbackDataSupplier", "there is something wrong in updateData", null);
        }
        SnsMethodCalculate.markEndTimeMs("updateData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
    }
}
