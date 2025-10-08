package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class e0 extends nx3.d0 {
    public String F;

    public static e0 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingSeparatorCompInfo");
        try {
            e0 e0Var = new e0();
            String str2 = "#F2F2F2";
            if (map.containsKey(str + ".bgColor")) {
                String str3 = (String) map.get(str + ".bgColor");
                if (!x8.K0(str3)) {
                    str2 = str3;
                }
                e0Var.F = str2;
            } else {
                e0Var.F = "#F2F2F2";
            }
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingSeparatorCompInfo");
            return e0Var;
        } catch (Throwable th6) {
            m2.e("AdLandingSeparatorCompInfo", "parse, exp is " + th6, null);
            m2.e("AdLandingSeparatorCompInfo", "parse, null", null);
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingSeparatorCompInfo");
            return null;
        }
    }
}
