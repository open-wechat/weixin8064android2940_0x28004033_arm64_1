package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final List a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseBulletComment", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion");
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".bulletComment");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String str2 = (String) map.get(sb6.toString());
            boolean z16 = x8.f182599a;
            String str3 = str2 != null ? str2 : "";
            if (str3.length() == 0) {
                break;
            }
            arrayList.add(str3);
            if (arrayList.size() >= 3) {
                break;
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parseBulletComment", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$Companion");
        return arrayList;
    }
}
