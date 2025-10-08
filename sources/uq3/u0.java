package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public String f375034a;

    /* renamed from: b, reason: collision with root package name */
    public String f375035b;

    @mx3.k1(flag = 4, resType = 2)
    public String backBorderImage;

    @mx3.k1
    public a1 buttonInfo;

    /* renamed from: c, reason: collision with root package name */
    public float f375036c;

    @mx3.k1(resType = 5)
    public AdClickActionInfo clickActionInfo;

    /* renamed from: d, reason: collision with root package name */
    public int f375037d;

    /* renamed from: e, reason: collision with root package name */
    public q84 f375038e;

    @mx3.k1(flag = 4, resType = 2)
    public String frontBorderImage;

    public static a1 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseButtonInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        a1 a1Var = new a1();
        String str2 = (String) map.get(str + ".icon");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        a1Var.f374846a = str2;
        String str3 = (String) map.get(str + ".title");
        a1Var.f374847b = str3 != null ? str3 : "";
        AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str + ".clickActionInfo");
        a1Var.btnClickActionInfo = adClickActionInfoF;
        adClickActionInfoF.f152819a = 4;
        SnsMethodCalculate.markEndTimeMs("parseButtonInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        return a1Var;
    }

    public static q84 c(Map map, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        q84 q84Var = new q84();
        String str2 = (String) map.get(str + ".id");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        q84Var.f408099d = "SlideFullCardAd_".concat(str2);
        q84Var.N = true;
        q84Var.f408100e = x8.D1((String) map.get(str + ".type"), 0);
        q84Var.f408122v = x8.D1((String) map.get(str + ".subtype"), 0);
        String str3 = (String) map.get(str + ".url");
        if (str3 == null) {
            str3 = "";
        }
        q84Var.f408102g = str3;
        q84Var.f408103h = x8.D1((String) map.get(str + ".url.$type"), 0);
        String str4 = (String) map.get(str + ".url.$md5");
        if (str4 == null) {
            str4 = "";
        }
        q84Var.f408129y = str4;
        String str5 = (String) map.get(str + ".thumb");
        q84Var.f408104i = str5 != null ? str5 : "";
        q84Var.f408106m = x8.D1((String) map.get(str + ".thumb.$type"), 0);
        s84 s84Var = new s84();
        q84Var.f408109p = s84Var;
        s84Var.f409682e = x8.D1((String) map.get(str + ".size.$height"), 0);
        q84Var.f408109p.f409681d = x8.D1((String) map.get(str + ".size.$width"), 0);
        q84Var.f408109p.f409683f = x8.D1((String) map.get(str + ".size.$totalSize"), 0);
        q84Var.Y = i16;
        SnsMethodCalculate.markEndTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        return q84Var;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        boolean z16 = this.f375037d == 1;
        SnsMethodCalculate.markEndTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
        return z16;
    }
}
