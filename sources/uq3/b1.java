package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class b1 {
    public b1(kotlin.jvm.internal.i iVar) {
    }

    public final c1 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity$Companion");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity$Companion");
            return null;
        }
        String str2 = (String) map.get(str.concat(".color"));
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(str.concat(".colorDark"));
        c1 c1Var = new c1(str2, str3 != null ? str3 : "");
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity$Companion");
        return c1Var;
    }
}
