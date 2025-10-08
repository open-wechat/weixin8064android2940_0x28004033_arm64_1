package xq3;

import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import yq3.c;

/* loaded from: classes4.dex */
public abstract class b {
    public static synchronized String a() {
        String strB;
        SnsMethodCalculate.markStartTimeMs("getAllDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        a aVar = new a();
        a.a(aVar, false, false);
        strB = a.b(aVar);
        boolean z16 = x8.f182599a;
        if (strB == null) {
            strB = "";
        }
        SnsMethodCalculate.markEndTimeMs("getAllDeviceInfo", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        return strB;
    }

    public static synchronized String b() {
        String strB;
        SnsMethodCalculate.markStartTimeMs("getAllDeviceInfoForJsapi", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        a aVar = new a();
        a.a(aVar, true, false);
        strB = a.b(aVar);
        boolean z16 = x8.f182599a;
        if (strB == null) {
            strB = "";
        }
        SnsMethodCalculate.markEndTimeMs("getAllDeviceInfoForJsapi", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        return strB;
    }

    public static String c() {
        SnsMethodCalculate.markStartTimeMs("getImeiWx", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        SnsMethodCalculate.markStartTimeMs("isReportIMEIWx", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markEndTimeMs("isReportIMEIWx", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        SnsMethodCalculate.markEndTimeMs("getImeiWx", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        return "";
    }

    public static String d() {
        SnsMethodCalculate.markStartTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        String strC = yq3.a.b() ? c.c() : "";
        SnsMethodCalculate.markEndTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        return strC;
    }

    public static String e() {
        SnsMethodCalculate.markStartTimeMs("getSysUserAgent", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        if (!yq3.a.c()) {
            SnsMethodCalculate.markEndTimeMs("getSysUserAgent", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
            return "";
        }
        String strB = c.b();
        SnsMethodCalculate.markEndTimeMs("getSysUserAgent", "com.tencent.mm.plugin.sns.ad.device.AdDeviceInfo");
        return strB;
    }
}
