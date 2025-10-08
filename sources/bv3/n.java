package bv3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.p1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import mt3.u1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public abstract class n {
    public static void a(AdSnsInfo adSnsInfo) {
        q84 q84VarB;
        SnsMethodCalculate.markStartTimeMs("checkDeleteLookbookAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        if (adSnsInfo == null) {
            m2.e("AdDeleteUtils", "checkDeleteLookbookAdVideoInfo, adSnsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("checkDeleteLookbookAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        ADXml adXml = adSnsInfo.getAdXml();
        if (!adXml.isLookbookCardAd()) {
            SnsMethodCalculate.markEndTimeMs("checkDeleteLookbookAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        List<wu3.q> listC = adXml.adLookbookInfo.c();
        if (b0.b(listC)) {
            m2.e("AdDeleteUtils", "checkDeleteLookbookAdVideoInfo, itemList empty", null);
            SnsMethodCalculate.markEndTimeMs("checkDeleteLookbookAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        for (wu3.q qVar : listC) {
            if (qVar != null && qVar.c() && (q84VarB = qVar.b()) != null) {
                f(q84VarB.f408099d);
                m2.j("AdDeleteUtils", "checkDeleteLookbookAdVideoInfo, mediaId=" + q84VarB.f408099d, null);
            }
        }
        q84 q84VarF = adXml.adLookbookInfo.f();
        if (q84VarF != null) {
            f(q84VarF.f408099d);
            m2.j("AdDeleteUtils", "checkDeleteLookbookAdVideoInfo splashCard, mediaId=" + q84VarF.f408099d, null);
        }
        SnsMethodCalculate.markEndTimeMs("checkDeleteLookbookAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
    }

    public static void b(AdSnsInfo adSnsInfo) {
        uq3.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("checkDeleteSlideFullCardVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        if (adSnsInfo == null) {
            m2.e("AdDeleteUtils", "checkDeleteSlideFullCardVideoInfo, adSnsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("checkDeleteSlideFullCardVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        ADXml adXml = adSnsInfo.getAdXml();
        if (!adXml.isSlideFullCard() || (x0Var = adXml.adSliderFullCardInfo) == null) {
            SnsMethodCalculate.markEndTimeMs("checkDeleteSlideFullCardVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        List<uq3.u0> list = x0Var.resInfoList;
        if (b0.b(list)) {
            m2.e("AdDeleteUtils", "checkDeleteSlideFullCardVideoInfo, resInfoList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("checkDeleteSlideFullCardVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (uq3.u0 u0Var : list) {
            SnsMethodCalculate.markStartTimeMs("deleteSlideFullCardVideoInternal", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            if (u0Var != null) {
                try {
                } catch (Throwable th6) {
                    m2.e("AdDeleteUtils", "deleteSlideFullCardVideoInternal, exp is " + th6, null);
                }
                if (u0Var.a()) {
                    String str = u0Var.f375038e.f408099d;
                    if (arrayList.contains(str)) {
                        SnsMethodCalculate.markEndTimeMs("deleteSlideFullCardVideoInternal", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
                    } else {
                        f(str);
                        arrayList.add(str);
                        m2.j("AdDeleteUtils", "deleteSlideFullCardVideoInternal, mediaId is " + str, null);
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("deleteSlideFullCardVideoInternal", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        }
        SnsMethodCalculate.markEndTimeMs("checkDeleteSlideFullCardVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
    }

    public static boolean c(long j16) {
        SnsMethodCalculate.markStartTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        try {
            boolean zD = d(l4.Ba().x0(j16));
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return zD;
        } catch (Throwable th6) {
            m2.e("AdDeleteUtils", "deleteAd0, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return false;
        }
    }

    public static boolean d(AdSnsInfo adSnsInfo) {
        SnsMethodCalculate.markStartTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        try {
            if (adSnsInfo == null) {
                m2.e("AdDeleteUtils", "deleteAd, snsInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            e(adSnsInfo);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j16 = adSnsInfo.field_snsId;
            boolean zDelete = l4.Ba().delete(j16);
            l4.Qb().x0(j16);
            p1.a(j16);
            int i16 = (int) (jCurrentTimeMillis2 - jCurrentTimeMillis);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            String strT0 = pw3.x0.t0(adSnsInfo.field_snsId);
            mt3.y0.b(strT0);
            tq3.e.f366563a.a(adSnsInfo.field_snsId);
            m2.j("AdDeleteUtils", "deleteAd, snsId=" + strT0 + ", ret=" + zDelete + ", delVideoInfoCost=" + i16 + ", totalCost=" + iCurrentTimeMillis, null);
            if (zDelete) {
                u1.a(23, 1);
            }
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return zDelete;
        } catch (Throwable th6) {
            m2.e("AdDeleteUtils", "deleteAd, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("deleteAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return false;
        }
    }

    public static void e(AdSnsInfo adSnsInfo) {
        r50 r50Var;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("deleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        try {
        } catch (Throwable th6) {
            m2.e("AdDeleteUtils", "deleteAdVideoInfo, exp=" + th6.toString(), null);
        }
        if (!g()) {
            m2.e("AdDeleteUtils", "deleteAdVideoInfo, expt closed!", null);
            SnsMethodCalculate.markEndTimeMs("deleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeLineObject timeLine = adSnsInfo.getTimeLine();
        b(adSnsInfo);
        a(adSnsInfo);
        if (timeLine != null && (r50Var = timeLine.ContentObj) != null) {
            int i16 = r50Var.f408747e;
            SnsMethodCalculate.markStartTimeMs("isVideoAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            boolean z16 = i16 == 5 || i16 == 15;
            SnsMethodCalculate.markEndTimeMs("isVideoAd", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            if (z16 && (linkedList = timeLine.ContentObj.f408750h) != null && linkedList.size() >= 1) {
                q84 q84Var = (q84) timeLine.ContentObj.f408750h.get(0);
                f(q84Var.f408099d);
                m2.j("AdDeleteUtils", "deleteAdVideoInfo, snsId=" + pw3.x0.t0(adSnsInfo.field_snsId) + ", rawMediaId=" + q84Var.f408099d + ", timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("deleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
    }

    public static void f(String str) {
        boolean zContains;
        String strH;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("doDelVideoInfoByMediaId", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("doDelVideoInfoByMediaId", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isMediaIdHasH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("isMediaIdHasH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
            zContains = false;
        } else {
            zContains = str.contains("_hvec");
            SnsMethodCalculate.markEndTimeMs("isMediaIdHasH265Flag", "com.tencent.mm.plugin.sns.ad.helper.AdH265Helper");
        }
        if (zContains) {
            strH = nr3.e0.h(str, false);
        } else {
            strH = str;
            str = nr3.e0.h(str, true);
        }
        boolean zD = aw0.m2.ya().d(str);
        h(zD, true);
        m2.j("AdDeleteUtils", "delVideoInfoByMediaId, mediaIdHasFlag=" + str + ", ret=" + zD, null);
        SnsMethodCalculate.markStartTimeMs("isDelNoFlagVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        try {
            z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_del_noflag_videoinfo, 0) > 0;
            SnsMethodCalculate.markEndTimeMs("isDelNoFlagVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        } catch (Throwable th6) {
            m2.e("AdDeleteUtils", "isDelNoFlagVideoInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isDelNoFlagVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            z16 = false;
        }
        if (z16) {
            boolean zD2 = aw0.m2.ya().d(strH);
            m2.j("AdDeleteUtils", "delVideoInfoByMediaId, mediaIdNoFlag=" + strH + ", ret=" + zD2, null);
            h(zD2, false);
        }
        SnsMethodCalculate.markEndTimeMs("doDelVideoInfoByMediaId", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
    }

    public static boolean g() {
        SnsMethodCalculate.markStartTimeMs("isDeleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_del_videoinfo, 1);
            m2.j("AdDeleteUtils", "isDeleteAdVideoInfo, expt=" + iSa, null);
            boolean z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("isDeleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeleteUtils", "isDeleteAdVideoInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isDeleteAdVideoInfo", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
            return true;
        }
    }

    public static void h(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("reportVideoInfoDelResult", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
        if (z17) {
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 25);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 26);
            }
        } else if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 27);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1907, 28);
        }
        SnsMethodCalculate.markEndTimeMs("reportVideoInfoDelResult", "com.tencent.mm.plugin.sns.ad.utils.AdDeleteUtils");
    }
}
