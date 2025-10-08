package qs3;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public abstract class i0 {
    public static final void a(l lVar) {
        SnsMethodCalculate.markStartTimeMs("fillWithAdInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
        if (lVar != null) {
            String strB = lVar.B();
            if (!(strB == null || strB.length() == 0)) {
                try {
                    Map mapC = da.c(lVar.B(), "ADInfo", null);
                    if (mapC == null) {
                        SnsMethodCalculate.markEndTimeMs("fillWithAdInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
                        return;
                    }
                    String strO = lVar.o();
                    if (strO == null || strO.length() == 0) {
                        String str = (String) mapC.get(".ADInfo.uxInfo");
                        boolean z16 = x8.f182599a;
                        if (str == null) {
                            str = "";
                        }
                        lVar.z(str);
                    }
                    String strC = lVar.c();
                    if (strC == null || strC.length() == 0) {
                        String str2 = (String) mapC.get(".ADInfo.session_data.aid");
                        boolean z17 = x8.f182599a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        lVar.v(str2);
                    }
                    String strM = lVar.m();
                    if (strM == null || strM.length() == 0) {
                        String str3 = (String) mapC.get(".ADInfo.session_data.trace_id");
                        boolean z18 = x8.f182599a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        lVar.y(str3);
                    }
                    String strP = lVar.p();
                    if (strP == null || strP.length() == 0) {
                        String str4 = (String) mapC.get(".ADInfo.viewid");
                        if (str4 == null) {
                            str4 = "";
                        }
                        lVar.A(str4);
                    }
                    String strF = lVar.f();
                    if (strF == null || strF.length() == 0) {
                        String str5 = (String) mapC.get(".ADInfo.commInfo");
                        String str6 = str5 != null ? str5 : "";
                        SnsMethodCalculate.markStartTimeMs("setCommInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                        lVar.f315186o = str6;
                        SnsMethodCalculate.markEndTimeMs("setCommInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                    }
                    SnsMethodCalculate.markEndTimeMs("fillWithAdInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
                    return;
                } catch (IndexOutOfBoundsException unused) {
                    m2.s("SnsAd.PageParameter", "the parse ad info xml failed!", null);
                    SnsMethodCalculate.markEndTimeMs("fillWithAdInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
                    return;
                }
            }
        }
        m2.e("SnsAd.PageParameter", "this object is null, or ad info is empty!!!", null);
        SnsMethodCalculate.markEndTimeMs("fillWithAdInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
    }

    public static final String b(l lVar) {
        SnsMethodCalculate.markStartTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
        String str = "";
        if (lVar == null) {
            m2.s("SnsAd.PageParameter", "the parameter object is null when get vangogh id", null);
            SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
            return "";
        }
        String strD = lVar.D();
        SnsMethodCalculate.markStartTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        if (strD.length() == 0) {
            m2.s("SnsAd.PageParameter", "dynamic canvas info is empty, it can't obtain vangogh id!!!", null);
            SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        } else {
            try {
                String strOptString = new JSONObject(strD).optString("vangogh_id");
                if (strOptString != null) {
                    str = strOptString;
                }
            } catch (JSONException unused) {
                m2.s("SnsAd.PageParameter", "the dynamicCanvasInfo isn't a json string???", null);
            }
            SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        }
        SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
        return str;
    }

    public static final void c(l lVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("initWithIntentExtra", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
        if (lVar == null || bundle == null) {
            m2.e("SnsAd.PageParameter", "this object is null, or extras is null!!!", null);
            SnsMethodCalculate.markEndTimeMs("initWithIntentExtra", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
            return;
        }
        String strK = c2.k(bundle, "sns_landing_pages_share_sns_id");
        if (strK == null) {
            strK = "";
        }
        lVar.x(strK);
        String strK2 = c2.k(bundle, "sns_landing_page_dynamic_canvas_query_key");
        if (strK2 == null) {
            strK2 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setPageKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.I = strK2;
        SnsMethodCalculate.markEndTimeMs("setPageKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.w(String.valueOf(c2.h(bundle, "sns_landing_pages_pageid", 0L)));
        String strK3 = c2.k(bundle, "sns_landing_page_canvas_dynamicinfo");
        if (strK3 == null) {
            strK3 = "";
        }
        lVar.I(strK3);
        String strK4 = c2.k(bundle, "sns_landing_pages_ux_info");
        if (strK4 == null) {
            strK4 = "";
        }
        lVar.z(strK4);
        String strK5 = c2.k(bundle, "sns_landing_pages_aid");
        if (strK5 == null) {
            strK5 = "";
        }
        lVar.v(strK5);
        String strK6 = c2.k(bundle, "sns_landing_pages_traceid");
        if (strK6 == null) {
            strK6 = "";
        }
        lVar.y(strK6);
        c2.k(bundle, "sns_landing_pages_extra");
        SnsMethodCalculate.markStartTimeMs("setExtraData", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        SnsMethodCalculate.markEndTimeMs("setExtraData", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int iF = c2.f(bundle, "sns_landing_pages_rec_src", 0);
        SnsMethodCalculate.markStartTimeMs("setRecSrc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.C = iF;
        SnsMethodCalculate.markEndTimeMs("setRecSrc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int iF2 = c2.f(bundle, "sns_landing_pages_from_outer_index", 0);
        SnsMethodCalculate.markStartTimeMs("setOutIndex", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.D = iF2;
        SnsMethodCalculate.markEndTimeMs("setOutIndex", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int iF3 = c2.f(bundle, "sns_landig_pages_origin_from_source", 0);
        SnsMethodCalculate.markStartTimeMs("setOriginSource", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        SnsMethodCalculate.markStartTimeMs("setOriginScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315172a = iF3;
        SnsMethodCalculate.markEndTimeMs("setOriginScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        SnsMethodCalculate.markEndTimeMs("setOriginSource", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int iF4 = c2.f(bundle, "sns_landig_pages_from_source", 0);
        SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315173b = iF4;
        SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean zB = c2.b(bundle, "sns_landing_is_native_sight_ad", false);
        SnsMethodCalculate.markStartTimeMs("setNativeAd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315174c = zB;
        SnsMethodCalculate.markEndTimeMs("setNativeAd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        String strK7 = c2.k(bundle, "sns_landing_pages_ad_info");
        if (strK7 == null) {
            strK7 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setAdInfoXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.H = strK7;
        SnsMethodCalculate.markEndTimeMs("setAdInfoXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        String strK8 = c2.k(bundle, "sns_landing_pages_extra_param");
        String str = strK8 != null ? strK8 : "";
        SnsMethodCalculate.markStartTimeMs("setOutExtraParam", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315190s = str;
        SnsMethodCalculate.markEndTimeMs("setOutExtraParam", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        long jH = c2.h(bundle, "sns_landing_page_sight_video_seek_time", 0L);
        SnsMethodCalculate.markStartTimeMs("setAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315189r = jH;
        SnsMethodCalculate.markEndTimeMs("setAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        long jH2 = c2.h(bundle, "sns_landing_pages_local_cache_time", 0L);
        SnsMethodCalculate.markStartTimeMs("setLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.M = jH2;
        SnsMethodCalculate.markEndTimeMs("setLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        int iF5 = c2.f(bundle, "sns_landing_page_half_screen_presentation_style", 0);
        SnsMethodCalculate.markStartTimeMs("setHalfScreenPresentationStyle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        lVar.E = iF5;
        SnsMethodCalculate.markEndTimeMs("setHalfScreenPresentationStyle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        boolean zB2 = c2.b(bundle, "sns_landing_page_half_screen_forbid_slide_top", false);
        SnsMethodCalculate.markStartTimeMs("setIsHalfScreenForbidSlideToTop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.A = zB2;
        SnsMethodCalculate.markEndTimeMs("setIsHalfScreenForbidSlideToTop", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        boolean zB3 = c2.b(bundle, "sns_landing_page_open_from_half_screen_mode", false);
        SnsMethodCalculate.markStartTimeMs("setIsOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        lVar.f315195x = zB3;
        SnsMethodCalculate.markEndTimeMs("setIsOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
        SnsMethodCalculate.markEndTimeMs("initWithIntentExtra", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
    }

    public static final void d(l lVar) {
        SnsMethodCalculate.markStartTimeMs("supplySomeId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
        if (lVar == null) {
            SnsMethodCalculate.markEndTimeMs("supplySomeId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
            return;
        }
        if (TextUtils.isEmpty(lVar.c()) && !TextUtils.isEmpty(fs3.h.a(lVar))) {
            lVar.v(l0.y(fs3.h.a(lVar)));
        }
        if (TextUtils.isEmpty(lVar.m()) && !TextUtils.isEmpty(fs3.h.a(lVar))) {
            lVar.y(l0.I(fs3.h.a(lVar)));
        }
        SnsMethodCalculate.markEndTimeMs("supplySomeId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageParamUtilKt");
    }
}
