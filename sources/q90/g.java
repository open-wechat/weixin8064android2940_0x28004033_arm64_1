package q90;

import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b
/* loaded from: classes4.dex */
public class g extends bv4.w implements r90.q3 {
    public String aa() {
        SnsMethodCalculate.markStartTimeMs("getAllDeviceInfo", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        String strA = xq3.b.a();
        SnsMethodCalculate.markEndTimeMs("getAllDeviceInfo", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        return strA;
    }

    public String da() {
        SnsMethodCalculate.markStartTimeMs("getAllDeviceInfoForJsapi", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        String strB = xq3.b.b();
        SnsMethodCalculate.markEndTimeMs("getAllDeviceInfoForJsapi", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        return strB;
    }

    public String fa() {
        SnsMethodCalculate.markStartTimeMs("getImeiWx", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        xq3.b.c();
        SnsMethodCalculate.markEndTimeMs("getImeiWx", "com.tencent.mm.feature.sns.AdDeviceInfoService");
        return "";
    }

    public String q8() {
        SnsMethodCalculate.markStartTimeMs(b6.NAME, "com.tencent.mm.feature.sns.AdDeviceInfoService");
        String strD = xq3.b.d();
        SnsMethodCalculate.markEndTimeMs(b6.NAME, "com.tencent.mm.feature.sns.AdDeviceInfoService");
        return strD;
    }
}
