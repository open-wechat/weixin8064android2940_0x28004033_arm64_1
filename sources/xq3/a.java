package xq3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONObject;
import pw3.d0;
import yq3.c;
import yq3.d;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f427070a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f427071b;

    /* renamed from: c, reason: collision with root package name */
    public String f427072c;

    /* renamed from: d, reason: collision with root package name */
    public int f427073d;

    /* renamed from: e, reason: collision with root package name */
    public String f427074e;

    /* renamed from: f, reason: collision with root package name */
    public String f427075f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f427076g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f427077h;

    public static a a(a aVar, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("genAllDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        aVar.f427076g = z16;
        aVar.f427077h = z17;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (yq3.a.b()) {
            SnsMethodCalculate.markStartTimeMs("genOAID", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
            aVar.f427070a = c.c();
            SnsMethodCalculate.markEndTimeMs("genOAID", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        } else {
            g0.INSTANCE.y(1896, 11);
        }
        SnsMethodCalculate.markStartTimeMs("isReportIMEI", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markEndTimeMs("isReportIMEI", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markStartTimeMs("isReportIMEIWx", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markEndTimeMs("isReportIMEIWx", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markStartTimeMs("isReportAndroidId", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markEndTimeMs("isReportAndroidId", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        if (yq3.a.a()) {
            SnsMethodCalculate.markStartTimeMs("genHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
            aVar.f427071b = d.c();
            aVar.f427072c = d.a("hw_sc.build.platform.version");
            aVar.f427073d = d.b();
            SnsMethodCalculate.markEndTimeMs("genHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        }
        if (yq3.a.d()) {
            SnsMethodCalculate.markStartTimeMs("genWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
            aVar.f427074e = c.d(aVar.f427077h);
            SnsMethodCalculate.markEndTimeMs("genWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        } else {
            g0.INSTANCE.y(1893, 6);
        }
        if (yq3.a.c()) {
            SnsMethodCalculate.markStartTimeMs("genSysUa", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
            aVar.f427075f = c.b();
            SnsMethodCalculate.markEndTimeMs("genSysUa", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        }
        m2.j("AdDeviceInfo", "genAllDeviceInfo, timeCost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", isForJsapi=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("genAllDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        return aVar;
    }

    public static String b(a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        aVar.getClass();
        String str = "";
        SnsMethodCalculate.markStartTimeMs("buildPartDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        try {
            g0 g0Var = g0.INSTANCE;
            g0Var.y(1896, 1);
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (!x8.K0(aVar.f427070a)) {
                jSONObject.put("oaid", aVar.f427070a);
                g0Var.y(1896, 4);
            }
            if (!x8.K0(null)) {
                jSONObject.put("imeiWx", (Object) null);
                g0Var.y(1896, 3);
            }
            if (!x8.K0(null)) {
                jSONObject.put("deviceId", (Object) null);
                g0Var.y(1896, 5);
            }
            if (!x8.K0(null)) {
                jSONObject.put("deviceId0", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("deviceId1", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("imei", (Object) null);
                g0Var.y(1896, 2);
            }
            if (!x8.K0(null)) {
                jSONObject.put("imei0", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("imei1", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("meid", (Object) null);
                g0Var.y(1896, 7);
            }
            if (!x8.K0(null)) {
                jSONObject.put("meid0", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("meid1", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("subscriberId", (Object) null);
                g0Var.y(1896, 6);
            }
            if (!x8.K0(null)) {
                jSONObject.put("uuid", (Object) null);
            }
            if (!x8.K0(null)) {
                jSONObject.put("androidId", (Object) null);
                g0Var.y(1896, 8);
            }
            if (yq3.a.a() && aVar.f427071b) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("is_harmony_os", aVar.f427071b);
                jSONObject2.put(TPDownloadProxyEnum.USER_OS_VERSION, aVar.f427072c);
                jSONObject2.put("harmony_pure_mode", aVar.f427073d);
                jSONObject.put("HarmonyInfo", jSONObject2);
            }
            if (!x8.K0(aVar.f427074e)) {
                try {
                    jSONObject.put("uaBuildInfo", new JSONObject(aVar.f427074e));
                    g0Var.y(1896, 10);
                } catch (Exception e16) {
                    g0.INSTANCE.y(1893, 7);
                    d0.a("webview_ua_info", "webViewUAInfoErr", 1, 0, "");
                    m2.e("AdDeviceInfo", "webViewUAInfo, info=" + aVar.f427074e + ", exp=" + e16.toString(), null);
                }
            }
            if (!x8.K0(aVar.f427075f)) {
                if (aVar.f427076g) {
                    jSONObject.put("sysUa", aVar.f427075f);
                }
                g0.INSTANCE.y(1896, 9);
            }
            String string = jSONObject.toString();
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("buildPartDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
            str = string;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo", "buildPartDeviceInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("buildPartDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo$Builder");
        return str;
    }
}
