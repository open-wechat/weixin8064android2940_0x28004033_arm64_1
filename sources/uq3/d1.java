package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374882a;

    public d1(String str) {
        this.f374882a = str;
    }

    public static final d1 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo$Companion");
        d1 d1Var = null;
        if (map == null || str == null || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo$Companion");
        } else {
            String str2 = (String) map.get(str.concat(".weWorkTailName"));
            if (str2 == null) {
                str2 = "";
            }
            d1Var = new d1(str2);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo");
        return d1Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getWeWorkTailName", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo");
        SnsMethodCalculate.markEndTimeMs("getWeWorkTailName", "com.tencent.mm.plugin.sns.ad.adxml.HeadWeWorkProfileInfo");
        return this.f374882a;
    }
}
