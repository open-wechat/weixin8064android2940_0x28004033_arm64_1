package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class v {

    /* renamed from: a */
    public boolean f375039a;

    /* renamed from: b */
    public String f375040b;

    @mx3.k1(resType = 2)
    public String cardImageUrl;

    public static v a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$TwistCardAnimInfo");
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$TwistCardAnimInfo");
            return null;
        }
        v vVar = new v();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".clockwise");
        vVar.f375039a = x8.D1((String) map.get(sb6.toString()), 0) == 1;
        String str2 = (String) map.get(str + ".transitionImg");
        if (str2 == null) {
            str2 = "";
        }
        vVar.cardImageUrl = str2;
        String str3 = (String) map.get(str + ".transitionColor");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(str + ".transitionColorAlpha");
        vVar.f375040b = pw3.l0.h0(str3, str4 != null ? str4 : "");
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$TwistCardAnimInfo");
        return vVar;
    }
}
