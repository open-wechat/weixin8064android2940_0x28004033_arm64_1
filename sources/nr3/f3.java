package nr3;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class f3 {

    /* renamed from: a */
    public static boolean f313630a;

    public static void a() {
        SnsMethodCalculate.markStartTimeMs("checkRespHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        try {
            SnsMethodCalculate.markStartTimeMs("reportAdResp", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1724, 5);
            SnsMethodCalculate.markEndTimeMs("reportAdResp", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            if (yq3.a.a() && yq3.d.c()) {
                SnsMethodCalculate.markStartTimeMs("reportRespIsSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                g0Var.y(1724, 3);
                SnsMethodCalculate.markEndTimeMs("reportRespIsSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                if (yq3.d.b() == 0) {
                    SnsMethodCalculate.markStartTimeMs("reportRespIsPureMode", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                    g0Var.y(1724, 4);
                    SnsMethodCalculate.markEndTimeMs("reportRespIsPureMode", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("checkRespHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
    }

    public static byte[] b(String str, int i16, boolean z16, long j16, boolean z17) {
        boolean z18;
        SnsMethodCalculate.markStartTimeMs("getAdPassThroughInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1724, 6);
            jSONObject.put("ua", xq3.b.e());
            boolean zC = yq3.d.c();
            if (yq3.a.a() && zC) {
                SnsMethodCalculate.markStartTimeMs("reportReqIsSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                g0Var.y(1724, 1);
                SnsMethodCalculate.markEndTimeMs("reportReqIsSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("is_harmony_os", zC);
                jSONObject2.put(TPDownloadProxyEnum.USER_OS_VERSION, yq3.d.a("hw_sc.build.platform.version"));
                int iB = yq3.d.b();
                if (iB == 0) {
                    SnsMethodCalculate.markStartTimeMs("reportReqIsPureMode", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                    g0Var.y(1724, 2);
                    SnsMethodCalculate.markEndTimeMs("reportReqIsPureMode", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                }
                jSONObject2.put("harmony_pure_mode", iB);
                jSONObject.put("HarmonyInfo", jSONObject2);
            }
            if (!x8.K0(str)) {
                jSONObject.put("sessionKeyAd", str);
            }
            String strC = c();
            if (x8.K0(strC)) {
                g0Var.y(1724, 9);
            } else {
                jSONObject.put("oaid", strC);
                g0Var.y(1724, 7);
            }
            JSONObject jSONObjectD = d();
            if (jSONObjectD != null) {
                jSONObject.put("webview_ua_info", jSONObjectD);
                g0Var.y(1724, 8);
            }
            jSONObject.put("adPullRecords", com.tencent.mm.plugin.sns.storage.s0.x0());
            if (e()) {
                jSONObject.put("supportCapability", e.a());
            }
            String strF = qs3.j.f();
            if (!x8.K0(strF)) {
                jSONObject.put("vangoghLibVersion", strF);
            }
            JSONObject jSONObjectA = d3.a();
            if (jSONObjectA != null) {
                jSONObject.putOpt("localAdRecords", jSONObjectA);
            }
            synchronized (f3.class) {
                SnsMethodCalculate.markStartTimeMs("isOldSnsTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                z18 = f313630a;
                SnsMethodCalculate.markEndTimeMs("isOldSnsTimeLine", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            }
            jSONObject.putOpt("oldSnsTimeline", Boolean.valueOf(z18));
            tq3.h.a(jSONObject, i16, j16, z16, z17);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String string = jSONObject.toString();
            com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "getAdPassThroughInfo, timeCost = " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ", ret = " + string, null);
            byte[] bytes = string.getBytes();
            SnsMethodCalculate.markEndTimeMs("getAdPassThroughInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            return bytes;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", th6.toString(), null);
            byte[] bArr = new byte[0];
            SnsMethodCalculate.markEndTimeMs("getAdPassThroughInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            return bArr;
        }
    }

    public static String c() {
        SnsMethodCalculate.markStartTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        SnsMethodCalculate.markStartTimeMs("isReqReportOaid", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        SnsMethodCalculate.markEndTimeMs("isReqReportOaid", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        String strD = xq3.b.d();
        com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "getOAID, value=" + strD, null);
        SnsMethodCalculate.markEndTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        return strD;
    }

    public static JSONObject d() {
        String strD;
        SnsMethodCalculate.markStartTimeMs("getWebViewBuildInfoJson", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        try {
            SnsMethodCalculate.markStartTimeMs("isReqReportWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            SnsMethodCalculate.markEndTimeMs("isReqReportWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            SnsMethodCalculate.markStartTimeMs("getWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
            if (yq3.a.d()) {
                strD = yq3.c.d(false);
                SnsMethodCalculate.markEndTimeMs("getWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
            } else {
                SnsMethodCalculate.markEndTimeMs("getWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
                strD = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "getWebViewBuildInfoJson, value=" + strD, null);
            if (!TextUtils.isEmpty(strD)) {
                JSONObject jSONObject = new JSONObject(strD);
                SnsMethodCalculate.markEndTimeMs("getWebViewBuildInfoJson", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                return jSONObject;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", "getWebViewBuildInfoJson, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getWebViewBuildInfoJson", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        return null;
    }

    public static boolean e() {
        SnsMethodCalculate.markStartTimeMs("isReqSupportHevcAndWebP", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_req_support_hevc_and_webp, 1);
            com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "isReqSupportHevcAndWebP, value is " + iSa, null);
            boolean z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("isReqSupportHevcAndWebP", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", "isReqSupportHevcAndWebP, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isReqSupportHevcAndWebP", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            return true;
        }
    }

    public static void f(String str) {
        SnsMethodCalculate.markStartTimeMs("sendGetHttpReqToDestIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("sendGetHttpReqToDestIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isReqIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        SnsMethodCalculate.markEndTimeMs("isReqIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
        ((rd5.t0) rd5.t0.f344539d).g(new e3(str));
        SnsMethodCalculate.markEndTimeMs("sendGetHttpReqToDestIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
    }
}
