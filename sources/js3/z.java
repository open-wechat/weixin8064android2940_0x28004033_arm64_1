package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class z extends nx3.d0 {
    public String F = "";
    public String G = "";
    public int H = 0;

    public static z b(Map map, String str, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingMBInfo");
        m2.j("AdLandingMBInfo", "create a mb info from xml", null);
        z zVar = new z();
        String str2 = (String) map.get(str + ".dsl");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        zVar.G = str2;
        String str3 = (String) map.get(str + ".frameSetName");
        zVar.F = str3 != null ? str3 : "";
        zVar.H = x8.D1((String) map.get(str + ".fullScreen"), 0);
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingMBInfo");
        return zVar;
    }
}
