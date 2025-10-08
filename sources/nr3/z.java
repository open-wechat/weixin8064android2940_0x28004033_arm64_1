package nr3;

import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class z {

    /* renamed from: a */
    public static final ArrayList f313933a;

    static {
        ArrayList arrayList = new ArrayList();
        f313933a = arrayList;
        Collections.addAll(arrayList, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 20, 24);
    }

    public static pw3.b a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": adReportParams is null", null);
            SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("bizInfo") && jSONObject.has("sourceInfo")) {
                String strOptString = jSONObject.optString("bizInfo");
                if (x8.K0(strOptString)) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": uxInfo is isNullOrNil", null);
                    SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    return null;
                }
                String strOptString2 = jSONObject.optString("sourceInfo");
                if (x8.K0(strOptString2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": sourceInfo is isNullOrNil", null);
                    SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                if (!jSONObject2.has("wxad") && !jSONObject2.has("xjad")) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": sourceParams not has wxad or xjad", null);
                    SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.has("wxad") ? jSONObject2.optJSONObject("wxad") : jSONObject2.has("xjad") ? jSONObject2.optJSONObject("xjad") : null;
                if (jSONObjectOptJSONObject == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": sourceJsonObj is null", null);
                    SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    return null;
                }
                pw3.b bVarT = pw3.l0.t(strOptString);
                bVarT.f331378a = strOptString;
                bVarT.f331379b = jSONObject2;
                bVarT.f331380c = jSONObjectOptJSONObject;
                SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                return bVarT;
            }
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", str + ": adReportJsonParams not has bizInfo or sourceInfo", null);
            SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return null;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", str + ": exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("getAdCommonData", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return null;
        }
    }

    public static void b(int i16, String str) {
        pw3.b bVarA;
        qw3.i iVarA;
        SnsMethodCalculate.markStartTimeMs("reportAdDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportAdDownload: adReportParams is " + str, null);
            bVarA = a("reportAdDownload", str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAdDownload: exp is " + th6, null);
        }
        if (bVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportAdDownload: adCommonData is null", null);
            SnsMethodCalculate.markEndTimeMs("reportAdDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        JSONObject jSONObject = bVarA.f331379b;
        JSONObject jSONObject2 = bVarA.f331380c;
        if (jSONObject != null && jSONObject2 != null) {
            if (jSONObject.has("xjad") && jSONObject2.opt(oa.b.SOURCE) != null) {
                pw3.e eVar = new pw3.e();
                eVar.m(i16);
                eVar.o(bVarA.f331378a);
                eVar.p(bVarA.f331381d);
                eVar.n(bVarA.f331382e);
                eVar.q(bVarA.f331383f);
                eVar.k(4);
                eVar.d(str);
                bv3.t0.a(eVar.a());
                if (i16 == 4001010 && (iVarA = qw3.i.a(jSONObject2.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME), 1, 1, "", bVarA.f331378a, "", null, false, str)) != null) {
                    qw3.h.i(iVarA);
                }
            }
            SnsMethodCalculate.markEndTimeMs("reportAdDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportAdDownload: sourceParams or sourceJsonObj is null", null);
        SnsMethodCalculate.markEndTimeMs("reportAdDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void c(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportAppMarketDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001002);
            eVar.o(cVar.f331387a);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(1);
            eVar.j(cVar.f331399m);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAppMarketDialogConfirm, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAppMarketDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void d(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportAppMarketDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001018);
            eVar.o(cVar.f331387a);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(1);
            eVar.j(cVar.f331399m);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAppMarketDialogShow, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAppMarketDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void e(pw3.c cVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportAppMarketInstallComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001017);
            eVar.k(i16);
            eVar.o(cVar.f331387a);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.g(cVar.f331395i);
            eVar.j(cVar.f331399m);
            if (!x8.K0(cVar.f331391e)) {
                eVar.d(cVar.f331391e);
            }
            if (i16 == 3) {
                eVar.f(cVar.f331388b);
                eVar.l(cVar.f331389c);
            }
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAppMarketInstallComplete, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAppMarketInstallComplete", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void f(pw3.c cVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportAppMarketOpen", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001016);
            eVar.k(i16);
            eVar.o(cVar.f331387a);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.j(cVar.f331399m);
            if (i16 == 3) {
                eVar.f(cVar.f331388b);
                eVar.l(cVar.f331389c);
            }
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAppMarketOpen, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAppMarketOpen", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void g(pw3.c cVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportAppMarketStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001014);
            eVar.k(i16);
            eVar.o(cVar.f331387a);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.j(cVar.f331399m);
            if (i16 == 3) {
                eVar.f(cVar.f331388b);
                eVar.l(cVar.f331389c);
            }
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportAppMarketStart, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAppMarketStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void h(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportCancelDownloadTaskStart but params is null", null);
            SnsMethodCalculate.markEndTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        pw3.e eVar = new pw3.e();
        eVar.m(4001074);
        eVar.o(cVar.f331387a);
        eVar.f(cVar.f331388b);
        eVar.l(cVar.f331389c);
        eVar.c(cVar.f331390d);
        eVar.p(cVar.f331392f);
        eVar.n(cVar.f331393g);
        eVar.q(cVar.f331394h);
        eVar.k(cVar.f331396j);
        bv3.t0.a(eVar.a());
        SnsMethodCalculate.markEndTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void i(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportDeepLinkDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4002009);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.h(cVar.f331397k);
            eVar.j(cVar.f331399m);
            eVar.i(1);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDeepLinkDialogConfirm, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDeepLinkDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void j(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportDeepLinkDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4002007);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.h(cVar.f331397k);
            eVar.j(cVar.f331399m);
            eVar.i(1);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDeepLinkDialogShow, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDeepLinkDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void k(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportDeepLinkStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4002001);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.h(cVar.f331397k);
            eVar.j(cVar.f331399m);
            eVar.i(1);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDeepLinkStart, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDeepLinkStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void l(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001002);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(4);
            eVar.e(cVar.f331398l);
            eVar.j(cVar.f331399m);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDialogConfirm, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDialogConfirm", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void m(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001018);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(4);
            eVar.e(cVar.f331398l);
            eVar.j(cVar.f331399m);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDialogShow, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDialogShow", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void n(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportHalfScreenClose", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001071);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(5);
            eVar.g(cVar.f331395i);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportHalfScreenClose, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportHalfScreenClose", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void o(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportHalfScreenOpenStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001065);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(5);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportHalfScreenOpenStart, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportHalfScreenOpenStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void p(pw3.c cVar) {
        SnsMethodCalculate.markStartTimeMs("reportHalfScreenOpenStartFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001066);
            eVar.o(cVar.f331387a);
            eVar.f(cVar.f331388b);
            eVar.l(cVar.f331389c);
            eVar.c(cVar.f331390d);
            eVar.p(cVar.f331392f);
            eVar.n(cVar.f331393g);
            eVar.q(cVar.f331394h);
            eVar.k(5);
            eVar.g(cVar.f331395i);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportHalfScreenOpenStartFinish, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportHalfScreenOpenStartFinish", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void q(boolean z16, SnsInfo snsInfo, int i16) {
        pw3.e eVar;
        SnsMethodCalculate.markStartTimeMs("reportInstallStatusBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportInstallStatusBeforeDownload, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("reportInstallStatusBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportInstallStatusBeforeDownload, adXml is null", null);
            SnsMethodCalculate.markEndTimeMs("reportInstallStatusBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        try {
            ADInfo adInfo = snsInfo.getAdInfo(i16);
            if (z16) {
                eVar = new pw3.e();
                eVar.m(4001019);
            } else {
                eVar = new pw3.e();
                eVar.m(4001020);
            }
            eVar.o(adInfo.uxInfo);
            eVar.c(adXml.adExtInfo);
            eVar.p(adInfo.aid);
            eVar.n(adInfo.traceid);
            eVar.q(adInfo.pId);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportInstallStatusBeforeDownload, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportInstallStatusBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void r(boolean z16, String str) {
        pw3.b bVarA;
        SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationAppInstallStatus", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationAppInstallStatus: adReportParams is " + str, null);
            bVarA = a("reportLaunchApplicationAppInstallStatus", str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportLaunchApplicationAppInstallStatus: exp is " + th6, null);
        }
        if (bVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationAppInstallStatus: adCommonData is null", null);
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppInstallStatus", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        JSONObject jSONObject = bVarA.f331379b;
        JSONObject jSONObject2 = bVarA.f331380c;
        if (jSONObject != null && jSONObject2 != null) {
            pw3.e eVar = new pw3.e();
            eVar.o(bVarA.f331378a);
            eVar.p(bVarA.f331381d);
            eVar.n(bVarA.f331382e);
            eVar.q(bVarA.f331383f);
            eVar.d(str);
            if (z16) {
                eVar.m(4001019);
            } else {
                eVar.m(4001020);
            }
            if (jSONObject.has("wxad")) {
                if (jSONObject2.optInt(oa.b.SOURCE) == 4) {
                    com.tencent.mm.sdk.platformtools.m2.s("AdConversionOnlineReportHelper", "source is wxad market download", null);
                    SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppInstallStatus", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
                    return;
                } else if (jSONObject2.opt(oa.b.SOURCE) != null) {
                    eVar.h(1);
                    eVar.i(1);
                    bv3.t0.a(eVar.a());
                }
            } else if (jSONObject.has("xjad") && jSONObject2.opt(oa.b.SOURCE) != null) {
                eVar.h(3);
                eVar.i(1);
                bv3.t0.a(eVar.a());
            }
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppInstallStatus", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationAppInstallStatus: sourceParams or sourceJsonObj is null", null);
        SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppInstallStatus", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }

    public static void s(mt3.a aVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportTimelineAdClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClick, params is null", null);
            SnsMethodCalculate.markEndTimeMs("reportTimelineAdClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        SnsAdClick snsAdClick = aVar.f306574j;
        if (snsAdClick == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClick, snsAdClick is null", null);
            SnsMethodCalculate.markEndTimeMs("reportTimelineAdClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        try {
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportTimelineAdClick, eventId is " + i16 + ", exp is " + th6.toString(), null);
        }
        if (f313933a.contains(Integer.valueOf(snsAdClick.f67323g))) {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportTimelineAdClick, except current click pos, the pos is " + snsAdClick.f67323g, null);
            SnsMethodCalculate.markEndTimeMs("reportTimelineAdClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            return;
        }
        pw3.e eVar = new pw3.e();
        eVar.m(i16);
        eVar.o(aVar.f306575k);
        eVar.c(aVar.f306576l);
        eVar.p(aVar.f306577m);
        eVar.n(aVar.f306578n);
        eVar.q(aVar.f306579o);
        bv3.t0.a(eVar.a());
        SnsMethodCalculate.markEndTimeMs("reportTimelineAdClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
    }
}
