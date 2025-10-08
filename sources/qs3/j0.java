package qs3;

import android.os.Bundle;
import bv3.t0;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f339568a = new j0();

    public final void a(int i16, int i17, l pageParam) {
        SnsMethodCalculate.markStartTimeMs("reportPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
        kotlin.jvm.internal.o.g(pageParam, "pageParam");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(i16);
            eVar.o(fs3.h.a(pageParam));
            eVar.q(l0.G(fs3.h.a(pageParam)));
            String strC = pageParam.c();
            String str = "";
            if (strC == null) {
                strC = "";
            }
            eVar.p(strC);
            String strM = pageParam.m();
            if (strM != null) {
                str = strM;
            }
            eVar.n(str);
            SnsMethodCalculate.markStartTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331424s = 10;
            SnsMethodCalculate.markEndTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            SnsMethodCalculate.markStartTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331407b = 14;
            SnsMethodCalculate.markEndTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            String strB = i0.b(pageParam);
            SnsMethodCalculate.markStartTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331427v = strB;
            SnsMethodCalculate.markEndTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.l(pageParam.l());
            String strF = j.f();
            SnsMethodCalculate.markStartTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331428w = strF;
            SnsMethodCalculate.markEndTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            if (i17 > 0) {
                eVar.g(i17);
            }
            if (i16 == 4003056) {
                SnsMethodCalculate.markStartTimeMs("getFrontPageStateInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
                String str2 = pageParam.f339572J;
                SnsMethodCalculate.markEndTimeMs("getFrontPageStateInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
                SnsMethodCalculate.markStartTimeMs("setPageExitAction", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                eVar.f331425t = str2;
                SnsMethodCalculate.markEndTimeMs("setPageExitAction", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 3);
            } else {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 2);
                if (!pageParam.s()) {
                    g0Var.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 4);
                } else if (pageParam.E() == 1) {
                    g0Var.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 5);
                } else {
                    g0Var.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 6);
                }
            }
            t0.b("sns_ad_vangogh_page", eVar.a().j());
        } catch (Throwable th6) {
            m2.e("SnsAd.VangoghPageReporter", "VangoghPageReporter::reportPageEvent error : " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportPageEvent", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
    }

    public final void b(Bundle data) {
        SnsMethodCalculate.markStartTimeMs("reportPageFailed", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
        kotlin.jvm.internal.o.g(data, "data");
        try {
            String strK = c2.k(data, "sns_landing_pages_traceid");
            String str = "";
            if (strK == null) {
                strK = "";
            }
            String strK2 = c2.k(data, "sns_landing_pages_aid");
            if (strK2 == null) {
                strK2 = "";
            }
            String strK3 = c2.k(data, "sns_landing_pages_ux_info");
            if (strK3 == null) {
                strK3 = "";
            }
            String strK4 = c2.k(data, "sns_landing_page_canvas_dynamicinfo");
            if (strK4 == null) {
                strK4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
            if (strK4.length() == 0) {
                m2.s("SnsAd.PageParameter", "dynamic canvas info is empty, it can't obtain vangogh id!!!", null);
                SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
            } else {
                try {
                    String strOptString = new JSONObject(strK4).optString("vangogh_id");
                    if (strOptString != null) {
                        str = strOptString;
                    }
                } catch (JSONException unused) {
                    m2.s("SnsAd.PageParameter", "the dynamicCanvasInfo isn't a json string???", null);
                }
                SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
            }
            String strF = j.f();
            pw3.e eVar = new pw3.e();
            SnsMethodCalculate.markStartTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331424s = 10;
            SnsMethodCalculate.markEndTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            SnsMethodCalculate.markStartTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331407b = 14;
            SnsMethodCalculate.markEndTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            SnsMethodCalculate.markStartTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331427v = str;
            SnsMethodCalculate.markEndTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.m(4003009);
            SnsMethodCalculate.markStartTimeMs("setOriginErrorCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331426u = 50100;
            SnsMethodCalculate.markEndTimeMs("setOriginErrorCode", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.p(strK2);
            eVar.n(strK);
            eVar.q(l0.G(strK3));
            SnsMethodCalculate.markStartTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            eVar.f331428w = strF;
            SnsMethodCalculate.markEndTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
            t0.b("sns_ad_vangogh_page", eVar.a().j());
        } catch (Throwable th6) {
            m2.e("SnsAd.VangoghPageReporter", "VangoghPageReporter::reportPageFailed error : " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportPageFailed", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
    }

    public final void c(int i16, ADInfo adInfo, String dynamicCanvasInfo, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportVangoghPreload", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
        kotlin.jvm.internal.o.g(adInfo, "adInfo");
        kotlin.jvm.internal.o.g(dynamicCanvasInfo, "dynamicCanvasInfo");
        String str = adInfo.uxInfo;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pw3.e eVar = new pw3.e();
        eVar.m(i16);
        eVar.o(str);
        String str3 = adInfo.pId;
        if (str3 == null) {
            str3 = "";
        }
        eVar.q(str3);
        String str4 = adInfo.aid;
        if (str4 == null) {
            str4 = "";
        }
        eVar.p(str4);
        String str5 = adInfo.traceid;
        if (str5 == null) {
            str5 = "";
        }
        eVar.n(str5);
        SnsMethodCalculate.markStartTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.f331424s = 10;
        SnsMethodCalculate.markEndTimeMs("setLpType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        SnsMethodCalculate.markStartTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.f331407b = 14;
        SnsMethodCalculate.markEndTimeMs("setServiceType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        SnsMethodCalculate.markStartTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        if (dynamicCanvasInfo.length() == 0) {
            m2.s("SnsAd.PageParameter", "dynamic canvas info is empty, it can't obtain vangogh id!!!", null);
            SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        } else {
            try {
                String strOptString = new JSONObject(dynamicCanvasInfo).optString("vangogh_id");
                if (strOptString != null) {
                    str2 = strOptString;
                }
            } catch (JSONException unused) {
                m2.s("SnsAd.PageParameter", "the dynamicCanvasInfo isn't a json string???", null);
            }
            SnsMethodCalculate.markEndTimeMs("getVangoghId", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
        }
        SnsMethodCalculate.markStartTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.f331427v = str2;
        SnsMethodCalculate.markEndTimeMs("setVangoghId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.l(0);
        String strF = j.f();
        SnsMethodCalculate.markStartTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.f331428w = strF;
        SnsMethodCalculate.markEndTimeMs("setJSBundleVersion", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        eVar.g(i17);
        t0.b("sns_ad_vangogh_page", eVar.a().j());
        SnsMethodCalculate.markEndTimeMs("reportVangoghPreload", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghPageReporter");
    }
}
