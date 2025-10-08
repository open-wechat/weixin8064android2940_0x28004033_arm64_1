package nr3;

import android.content.Context;
import android.util.ArrayMap;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pp2.d6;
import pp2.r8;

/* loaded from: classes4.dex */
public abstract class c5 {

    /* renamed from: a */
    public static final List f313582a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public static final Map f313583b = Collections.synchronizedMap(new HashMap());

    /* renamed from: c */
    public static r8 f313584c;

    public static void a(ADXml aDXml, String str) {
        AdClickActionInfo adClickActionInfoA;
        AdClickActionInfo adClickActionInfo;
        AdClickActionInfo adClickActionInfo2;
        AdClickActionInfo adClickActionInfo3;
        AdClickActionInfo adClickActionInfo4;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markStartTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else {
            com.tencent.mm.plugin.sns.storage.g gVar = aDXml.adFinderInfo;
            if (gVar != null) {
                i(gVar.f156260c, str);
            }
            AdClickActionInfo adClickActionInfo5 = aDXml.adActionLinkClickInfo;
            if (adClickActionInfo5 != null) {
                i(adClickActionInfo5.f152836i0, str);
            }
            ADXml.AdCardActionBtnInfo adCardActionBtnInfo = aDXml.adCardActionBtnInfo;
            if (adCardActionBtnInfo != null && (adClickActionInfo4 = adCardActionBtnInfo.clickActionInfo) != null) {
                i(adClickActionInfo4.f152836i0, str);
            }
            uq3.y0 y0Var = aDXml.adTagBtnInfo;
            if (y0Var != null && (adClickActionInfo3 = y0Var.clickActionInfo) != null) {
                i(adClickActionInfo3.f152836i0, str);
            }
            com.tencent.mm.plugin.sns.storage.o adSelectInfo = aDXml.getAdSelectInfo();
            if (adSelectInfo != null) {
                AdClickActionInfo adClickActionInfo6 = adSelectInfo.adSelectCardClickInfoLeft;
                if (adClickActionInfo6 != null) {
                    i(adClickActionInfo6.f152836i0, str);
                }
                AdClickActionInfo adClickActionInfo7 = adSelectInfo.adSelectCardClickInfoRight;
                if (adClickActionInfo7 != null) {
                    i(adClickActionInfo7.f152836i0, str);
                }
            }
            uq3.x0 x0Var = aDXml.adSliderFullCardInfo;
            if (x0Var != null) {
                List<uq3.u0> list = x0Var.resInfoList;
                if (!bv3.b0.b(list)) {
                    for (uq3.u0 u0Var : list) {
                        if (u0Var != null) {
                            AdClickActionInfo adClickActionInfo8 = u0Var.clickActionInfo;
                            if (adClickActionInfo8 != null) {
                                i(adClickActionInfo8.f152836i0, str);
                            }
                            uq3.a1 a1Var = u0Var.buttonInfo;
                            if (a1Var != null && (adClickActionInfo2 = a1Var.btnClickActionInfo) != null) {
                                i(adClickActionInfo2.f152836i0, str);
                            }
                        }
                    }
                    AdClickActionInfo adClickActionInfo9 = aDXml.adSliderFullCardInfo.overSlideJumpInfo;
                    if (adClickActionInfo9 != null) {
                        i(adClickActionInfo9.f152836i0, str);
                    }
                }
            }
            com.tencent.mm.plugin.sns.storage.n nVar = aDXml.adFullCardInfo;
            if (nVar != null && (adClickActionInfo = nVar.gestureClickActionInfo) != null) {
                i(adClickActionInfo.f152836i0, str);
            }
            SnsMethodCalculate.markStartTimeMs("doReqLookbookAdFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            if (aDXml.isLookbookCardAd()) {
                List<wu3.q> listC = aDXml.adLookbookInfo.c();
                if (bv3.b0.b(listC)) {
                    SnsMethodCalculate.markEndTimeMs("doReqLookbookAdFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                    SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                } else {
                    for (wu3.q qVar : listC) {
                        if (qVar != null && (adClickActionInfoA = qVar.a()) != null) {
                            i(adClickActionInfoA.f152836i0, str);
                        }
                    }
                    AdClickActionInfo adClickActionInfoD = aDXml.adLookbookInfo.d();
                    if (adClickActionInfoD != null) {
                        i(adClickActionInfoD.f152836i0, str);
                    }
                    SnsMethodCalculate.markEndTimeMs("doReqLookbookAdFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                    SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("doReqLookbookAdFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void b(ADInfo aDInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markStartTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (aDInfo == null || bv3.b0.b(aDInfo.adClickActionInfoList)) {
            SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else {
            for (AdClickActionInfo adClickActionInfo : aDInfo.adClickActionInfoList) {
                if (adClickActionInfo != null) {
                    i(adClickActionInfo.f152836i0, str);
                }
            }
            SnsMethodCalculate.markEndTimeMs("doReqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void c(Context context, ADXml aDXml, SnsInfo snsInfo, int i16) {
        AdClickActionInfo adClickActionInfoA;
        AdClickActionInfo adClickActionInfo;
        AdClickActionInfo adClickActionInfo2;
        AdClickActionInfo adClickActionInfo3;
        AdClickActionInfo adClickActionInfo4;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markStartTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else {
            uq3.b0 b0Var = aDXml.adFinderLiveInfo;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                e(snsInfo, i16, 3, context, b0Var.f374850a, b0Var.f374851b, b0Var.f374852c, b0Var.f374853d);
                SnsMethodCalculate.markEndTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            }
            AdClickActionInfo adClickActionInfo5 = aDXml.adActionLinkClickInfo;
            if (adClickActionInfo5 != null) {
                f(snsInfo, i16, context, adClickActionInfo5);
            }
            ADXml.AdCardActionBtnInfo adCardActionBtnInfo = aDXml.adCardActionBtnInfo;
            if (adCardActionBtnInfo != null && (adClickActionInfo4 = adCardActionBtnInfo.clickActionInfo) != null) {
                f(snsInfo, i16, context, adClickActionInfo4);
            }
            uq3.y0 y0Var = aDXml.adTagBtnInfo;
            if (y0Var != null && (adClickActionInfo3 = y0Var.clickActionInfo) != null) {
                f(snsInfo, i16, context, adClickActionInfo3);
            }
            com.tencent.mm.plugin.sns.storage.o adSelectInfo = aDXml.getAdSelectInfo();
            if (adSelectInfo != null) {
                AdClickActionInfo adClickActionInfo6 = adSelectInfo.adSelectCardClickInfoLeft;
                if (adClickActionInfo6 != null) {
                    f(snsInfo, i16, context, adClickActionInfo6);
                }
                AdClickActionInfo adClickActionInfo7 = adSelectInfo.adSelectCardClickInfoRight;
                if (adClickActionInfo7 != null) {
                    f(snsInfo, i16, context, adClickActionInfo7);
                }
            }
            uq3.x0 x0Var = aDXml.adSliderFullCardInfo;
            if (x0Var != null) {
                List<uq3.u0> list = x0Var.resInfoList;
                if (!bv3.b0.b(list)) {
                    for (uq3.u0 u0Var : list) {
                        if (u0Var != null) {
                            AdClickActionInfo adClickActionInfo8 = u0Var.clickActionInfo;
                            if (adClickActionInfo8 != null) {
                                f(snsInfo, i16, context, adClickActionInfo8);
                            }
                            uq3.a1 a1Var = u0Var.buttonInfo;
                            if (a1Var != null && (adClickActionInfo2 = a1Var.btnClickActionInfo) != null) {
                                f(snsInfo, i16, context, adClickActionInfo2);
                            }
                        }
                    }
                    AdClickActionInfo adClickActionInfo9 = aDXml.adSliderFullCardInfo.overSlideJumpInfo;
                    if (adClickActionInfo9 != null) {
                        f(snsInfo, i16, context, adClickActionInfo9);
                    }
                }
            }
            com.tencent.mm.plugin.sns.storage.n nVar = aDXml.adFullCardInfo;
            if (nVar != null && (adClickActionInfo = nVar.gestureClickActionInfo) != null) {
                f(snsInfo, i16, context, adClickActionInfo);
            }
            SnsMethodCalculate.markStartTimeMs("doCacheLookbookFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            if (aDXml.isLookbookCardAd()) {
                List<wu3.q> listC = aDXml.adLookbookInfo.c();
                if (bv3.b0.b(listC)) {
                    SnsMethodCalculate.markEndTimeMs("doCacheLookbookFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                    SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                } else {
                    for (wu3.q qVar : listC) {
                        if (qVar == null && (adClickActionInfoA = qVar.a()) != null) {
                            f(snsInfo, i16, context, adClickActionInfoA);
                        }
                    }
                    AdClickActionInfo adClickActionInfoD = aDXml.adLookbookInfo.d();
                    if (adClickActionInfoD != null) {
                        f(snsInfo, i16, context, adClickActionInfoD);
                    }
                    SnsMethodCalculate.markEndTimeMs("doCacheLookbookFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                    SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("doCacheLookbookFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
                SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void d(Context context, ADInfo aDInfo, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        SnsMethodCalculate.markStartTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (aDInfo == null || bv3.b0.b(aDInfo.adClickActionInfoList)) {
            SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        } else {
            for (AdClickActionInfo adClickActionInfo : aDInfo.adClickActionInfoList) {
                if (adClickActionInfo != null) {
                    f(snsInfo, i16, context, adClickActionInfo);
                }
            }
            SnsMethodCalculate.markEndTimeMs("doPreloadFinderInfo", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void e(SnsInfo snsInfo, int i16, int i17, Context context, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        v52.c5 c5VarA;
        String str8 = "doCacheFinderLivingRoom";
        SnsMethodCalculate.markStartTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        ADInfo adInfo = snsInfo.getAdInfo(i16);
        if (adInfo == null || !adInfo.preloadFinderLive) {
            SnsMethodCalculate.markEndTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        if (x8.N0(str, str2, str3, str4)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "doCacheFinderLivingRoom, username, liveId, feedExportId or feedNonceId is null", null);
            SnsMethodCalculate.markEndTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        String strV = pw3.x0.V(snsInfo);
        String strL = u4.l(snsInfo.getUxinfo(), strV, i17);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("is_from_ad", Boolean.TRUE);
        arrayMap.put("key_extra_info", strL);
        a5 a5Var = new a5();
        SnsMethodCalculate.markStartTimeMs("doPreloadFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FinderLivingRequest", "doPreloadFinderLivingRoom, liveId=" + str2 + ", username=" + str + ", snsId=" + strV, null);
            c5VarA = fr3.h.a();
        } catch (Throwable th6) {
            th = th6;
            str5 = "doCacheFinderLivingRoom";
            str6 = "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest";
            str7 = "doPreloadFinderLivingRoom";
            str8 = "SnsAd.FinderLivingRequest";
        }
        if (c5VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.FinderLivingRequest", "the IFinderUtilApi is null in doPreloadFinderLivingRoom, is there something wrong in wechat??!!, snsId=" + strV, null);
            SnsMethodCalculate.markEndTimeMs("doPreloadFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            str5 = "doCacheFinderLivingRoom";
            SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        }
        long jE1 = x8.E1(str2);
        try {
            if (jE1 != 0) {
                str6 = "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest";
                str7 = "doPreloadFinderLivingRoom";
                str5 = "doCacheFinderLivingRoom";
                str8 = "SnsAd.FinderLivingRequest";
                ((v52.p3) c5VarA).d(context, str, jE1, str3, str4, arrayMap, new fr3.g(strV, 4, a5Var), new fr3.e(strV, 4, a5Var));
            } else {
                str5 = "doCacheFinderLivingRoom";
                str6 = "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest";
                str7 = "doPreloadFinderLivingRoom";
                str8 = "SnsAd.FinderLivingRequest";
                com.tencent.mm.sdk.platformtools.m2.e(str8, "is the liveId not number in doPreloadFinderLivingRoom????, snsId=" + strV + ", livingId=" + jE1, null);
            }
        } catch (Throwable th7) {
            th = th7;
            com.tencent.mm.sdk.platformtools.m2.e(str8, "doPreloadFinderLivingRoom is failed! sns id = " + strV + ", exp=" + th.toString(), null);
            try {
                a5Var.a(strV, 4, -1, null);
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs(str7, str6);
            SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs(str7, str6);
        SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void f(SnsInfo snsInfo, int i16, Context context, AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        e(snsInfo, i16, u4.c(adClickActionInfo.f152819a), context, adClickActionInfo.finderUsername, adClickActionInfo.finderLiveId, adClickActionInfo.f152824c0, adClickActionInfo.f152826d0);
        SnsMethodCalculate.markEndTimeMs("doCacheFinderLivingRoom", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void g(String str, int i16, nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("doPreloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (d0Var instanceof js3.h) {
            js3.h hVar = (js3.h) d0Var;
            if (!x8.K0(hVar.f283959s1)) {
                AdLandingPagesProxy.getInstance().preloadFinderFeeds(str, i16, hVar.f283959s1);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doPreloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void h(String str) {
        SnsMethodCalculate.markStartTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        List list = f313582a;
        if (list.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "reqFinderFeedsObjectIds start, exportId is " + str, null);
        list.add(str);
        if (f313584c == null) {
            ((com.tencent.mm.plugin.finder.service.m2) ((d6) bv4.n0.c(d6.class))).getClass();
            com.tencent.mm.plugin.finder.service.c2 c2Var = new com.tencent.mm.plugin.finder.service.c2();
            f313584c = c2Var;
            c2Var.f118573b = new b5();
        }
        ((com.tencent.mm.plugin.finder.service.m2) ((d6) bv4.n0.c(d6.class))).aa(42, str, true, null, new v4());
        SnsMethodCalculate.markEndTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }

    public static void i(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        List list = f313582a;
        if (list.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "onAddAppear req finderFeedsObjectIds start, exportId is " + str, null);
        list.add(str);
        ((com.tencent.mm.plugin.finder.service.m2) ((d6) bv4.n0.c(d6.class))).aa(42, str, true, str2, new y4());
        SnsMethodCalculate.markEndTimeMs("reqFinderFeedsObjectId", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper");
    }
}
