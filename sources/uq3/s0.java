package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public long f375023a;

    /* renamed from: b, reason: collision with root package name */
    public long f375024b;

    /* renamed from: c, reason: collision with root package name */
    public String f375025c;

    /* renamed from: d, reason: collision with root package name */
    public String f375026d;

    /* renamed from: e, reason: collision with root package name */
    public String f375027e;

    /* renamed from: f, reason: collision with root package name */
    public String f375028f;

    public static s0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdPromotionInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdPromotionInfo");
            return null;
        }
        String str2 = (String) map.get(str + ".endTime");
        long jE1 = x8.E1(str2);
        if (TextUtils.isEmpty(str2) || jE1 == 0) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdPromotionInfo");
            return null;
        }
        s0 s0Var = new s0();
        s0Var.f375024b = jE1 * 1000;
        s0Var.f375023a = x8.E1((String) map.get(str + ".startTime")) * 1000;
        String str3 = (String) map.get(str + ".barBgColor");
        if (str3 == null) {
            str3 = "";
        }
        s0Var.f375025c = str3;
        String str4 = (String) map.get(str + ".barBgAlpha");
        if (str4 == null) {
            str4 = "";
        }
        s0Var.f375026d = str4;
        x8.C1((String) map.get(str + ".leftTitleType"));
        String str5 = (String) map.get(str + ".leftTitle");
        if (str5 == null) {
            str5 = "";
        }
        s0Var.f375027e = str5;
        String str6 = (String) map.get(str + ".rightTitle");
        s0Var.f375028f = str6 != null ? str6 : "";
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdPromotionInfo");
        return s0Var;
    }
}
