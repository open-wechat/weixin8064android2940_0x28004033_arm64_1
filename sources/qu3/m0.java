package qu3;

import aw0.g2;
import aw0.t2;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class m0 {
    public static List a(SnsInfo snsInfo, PInt pInt, String str, boolean z16) {
        dm.n nVarB;
        int i16;
        SnsMethodCalculate.markStartTimeMs("createLookbookAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        if (snsInfo == null || !snsInfo.isLookbookCardAd()) {
            m2.e("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, snsInfo==null or !lookbookAD", null);
            SnsMethodCalculate.markEndTimeMs("createLookbookAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        wu3.m mVar = snsInfo.getAdXml().adLookbookInfo;
        if (mVar == null) {
            m2.e("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, adLookbookInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("createLookbookAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        List<wu3.q> listC = mVar.c();
        if (bv3.b0.b(listC)) {
            m2.e("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, itemList is empty", null);
            SnsMethodCalculate.markEndTimeMs("createLookbookAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        pInt.value = 100;
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        ADInfo adInfo = snsInfo.getAdInfo();
        sq3.b adPreloadConfig = adInfo == null ? null : adInfo.getAdPreloadConfig();
        if (adPreloadConfig == null || (i16 = adPreloadConfig.f357978b) <= 0) {
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, use default ratio: " + pInt.value + ", snsId is " + strT0, null);
        } else {
            pInt.value = i16;
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, use config ratio: " + pInt.value + ", snsId is " + strT0, null);
        }
        ArrayList arrayList = new ArrayList();
        String localid = snsInfo.getLocalid();
        for (wu3.q qVar : listC) {
            if (qVar == null || !qVar.c()) {
                m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, item!=sight", null);
            } else {
                dm.n nVarB2 = b(snsInfo, qVar.b(), localid, str, pInt, z16);
                if (nVarB2 != null) {
                    arrayList.add(nVarB2);
                }
            }
        }
        q84 q84VarF = mVar.f();
        if (q84VarF != null && (nVarB = b(snsInfo, q84VarF, localid, str, pInt, z16)) != null) {
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createLookbookAdPreloadTask, brandNewMedia", null);
            arrayList.add(nVarB);
        }
        SnsMethodCalculate.markEndTimeMs("createLookbookAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        return arrayList;
    }

    public static dm.n b(SnsInfo snsInfo, q84 q84Var, String str, String str2, PInt pInt, boolean z16) {
        String str3;
        t2 t2Var;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        if (snsInfo == null || q84Var == null) {
            m2.s("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, current video is already download finish, do nothing", null);
            SnsMethodCalculate.markEndTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        String strD = pw3.l0.d(str, q84Var.f408099d + "_");
        String strI = d7.i(strD, q84Var);
        m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, localId is " + str + ", fakeLocalId is " + strD + ", finishPath is " + strI, null);
        if (!x8.K0(strI)) {
            m2.s("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, current video is already download finish, do nothing", null);
            aw0.m2.ma().f(q84Var.M, z16 ? 4 : 3, w6.l(strI), snsInfo.getUserName(), "", 0, "", q84Var.f408102g, str2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 147L, 1L, false);
            SnsMethodCalculate.markEndTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        boolean zV = w6.v(d7.n(q84Var.f408099d));
        String strP = d7.p(q84Var);
        m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, realLocalId: [%s], fakeLocalId: [%s], media id: [%s], duration: [%f], preloadPercent [%d], snsId: [%s], file: [%s]", str, strD, q84Var.f408099d, Float.valueOf(q84Var.R), Integer.valueOf(pInt.value), strT0, strP);
        t2 t2VarL = d7.l(strD, q84Var.f408099d, q84Var.U, q84Var.Y);
        if (t2VarL != null) {
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, video info: %s", t2VarL.toString());
            if (x8.K0(strP) || !w6.k(strP)) {
                str3 = strP;
                t2Var = t2VarL;
                m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, sns: [%s], fakeLocalId: [%s], videoFinishFilePath [%s], filePath [%s] is null or file maybe delete.", str, strD, strI, str3);
            } else {
                int i16 = t2VarL.f9969f;
                if (i16 > 0 && Math.ceil((t2VarL.I * 100.0d) / i16) >= pInt.value) {
                    m2.s("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, sns: [%s], fakeLocalId: [%s], videoFinishFilePath [%s], filePath [%s] already preload finish, do nothing.", str, strD, strI, strP);
                    SnsMethodCalculate.markEndTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
                    return null;
                }
                m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, sns: [%s], fakeLocalId: [%s], videoFinishFilePath [%s], filePath [%s] has not preload finish, preloadSize is %d, totalLength is %d, preloadPercent value is %d.", str, strD, strI, strP, Integer.valueOf(t2VarL.I), Integer.valueOf(t2VarL.f9969f), Integer.valueOf(pInt.value));
                str3 = strP;
                t2Var = t2VarL;
            }
        } else {
            str3 = strP;
            t2Var = t2VarL;
        }
        if (t2Var == null) {
            d7.v(strD, q84Var.f408099d, 30, q84Var, str3);
            z17 = true;
        } else {
            d7.y(t2Var, q84Var.f408099d, 30);
            z17 = false;
        }
        boolean z18 = z17;
        m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask fakeLocalId: [%s] preload stream download sns video %s mkDir %b", strD, str3, Boolean.valueOf(zV));
        com.tencent.mm.storage.w6 w6VarC = com.tencent.mm.storage.w6.c();
        w6VarC.f183871b = snsInfo.getCreateTime();
        SnsMethodCalculate.markStartTimeMs("setSight", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        SnsMethodCalculate.markEndTimeMs("setSight", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        String str4 = q84Var.f408102g;
        SnsMethodCalculate.markStartTimeMs("setUrl", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        SnsMethodCalculate.markEndTimeMs("setUrl", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        SnsMethodCalculate.markStartTimeMs("setThumb", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        SnsMethodCalculate.markEndTimeMs("setThumb", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        g2.aa();
        dm.n nVarI = aw0.m2.ga().i(w6VarC, str4, str3, d7.g(strD, q84Var), 2, q84Var.N, q84Var.f408099d, q84Var.D, q84Var.E, q84Var.U, q84Var);
        if (nVarI == null) {
            m2.s("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, checkCanSnsOnlineVideo, taskInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        if (z18) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 35);
        }
        nVarI.field_fileType = CdnLogic.kMediaTypeAdVideo;
        nVarI.L1 = q84Var.M;
        nVarI.field_preloadRatio = pInt.value;
        nVarI.H1 = str2;
        nVarI.S1 = q84Var.f408099d;
        String userName = snsInfo.getUserName();
        nVarI.f214981z1 = userName;
        nVarI.A1 = userName;
        nVarI.f214964s = n7.r(q84Var);
        String str5 = q84Var.U;
        nVarI.O1 = str5;
        m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createMultiVideoAdPreloadTask, download video flag: %s", str5);
        SnsMethodCalculate.markEndTimeMs("createMultiVideoAdPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        return nVarI;
    }

    public static List c(SnsInfo snsInfo, PInt pInt, String str, boolean z16) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("createSlideFullCardPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        Object[] objArr = null;
        if (snsInfo == null || snsInfo.getAdXml().adSliderFullCardInfo == null) {
            m2.e("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, snsInfo or adSliderFullCardInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("createSlideFullCardPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        List<uq3.u0> list = snsInfo.getAdXml().adSliderFullCardInfo.resInfoList;
        if (bv3.b0.b(list)) {
            m2.e("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, adSlideFullCardItemInfoList is null", null);
            SnsMethodCalculate.markEndTimeMs("createSlideFullCardPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String localid = snsInfo.getLocalid();
        pInt.value = 100;
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        ADInfo adInfo = snsInfo.getAdInfo();
        sq3.b adPreloadConfig = adInfo == null ? null : adInfo.getAdPreloadConfig();
        if (adPreloadConfig == null || (i16 = adPreloadConfig.f357978b) <= 0) {
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, use default ratio: " + pInt.value + ", snsId is " + strT0, null);
        } else {
            pInt.value = i16;
            m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, use config ratio: " + pInt.value + ", snsId is " + strT0, null);
        }
        for (uq3.u0 u0Var : list) {
            if (u0Var == null || !u0Var.a()) {
                m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, adSlideFullCardItemInfo is null or is not sight", null);
                objArr = null;
            } else {
                q84 q84Var = u0Var.f375038e;
                if (arrayList2.contains(q84Var.f408099d)) {
                    m2.j("SlideFullCard.MicroMsg.SnsVideoService", "createSlideFullCardPreloadTask, mediaIdList contains mediaId " + q84Var.f408099d, objArr);
                } else {
                    dm.n nVarB = b(snsInfo, q84Var, localid, str, pInt, z16);
                    if (nVarB != null) {
                        arrayList.add(nVarB);
                        arrayList2.add(q84Var.f408099d);
                    }
                    objArr = null;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("createSlideFullCardPreloadTask", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        return arrayList;
    }

    public static q84 d(SnsInfo snsInfo, String str) {
        q84 q84VarB;
        SnsMethodCalculate.markStartTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        if (snsInfo != null && snsInfo.isLookbookCardAd()) {
            wu3.m mVar = snsInfo.getAdXml().adLookbookInfo;
            if (mVar == null) {
                m2.e("SlideFullCard.MicroMsg.SnsVideoService", "getLookbookAdMediaById, adLookbookInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
                return null;
            }
            List<wu3.q> listC = mVar.c();
            if (bv3.b0.b(listC)) {
                m2.e("SlideFullCard.MicroMsg.SnsVideoService", "getLookbookAdMediaById, lookbookAd itemList empty", null);
                SnsMethodCalculate.markEndTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
                return null;
            }
            for (wu3.q qVar : listC) {
                if (qVar != null && (q84VarB = qVar.b()) != null && !x8.N0(str, q84VarB.f408099d) && x8.D0(str, q84VarB.f408099d)) {
                    m2.j("SlideFullCard.MicroMsg.SnsVideoService", "getLookbookAdMediaById, find lookbookAd media, mediaId=" + str, null);
                    SnsMethodCalculate.markEndTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
                    return q84VarB;
                }
            }
            q84 q84VarF = mVar.f();
            if (q84VarF != null && !x8.N0(str, q84VarF.f408099d) && x8.D0(str, q84VarF.f408099d)) {
                m2.j("SlideFullCard.MicroMsg.SnsVideoService", "getLookbookAdMediaById, find lookbookAd splashCardMedia, mediaId=" + str, null);
                SnsMethodCalculate.markEndTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
                return q84VarF;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getLookbookAdMediaById", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdOnlineVideoPreloadHelper");
        return null;
    }
}
