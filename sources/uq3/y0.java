package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class y0 {

    /* renamed from: a */
    public String f375058a;

    /* renamed from: b */
    public String f375059b;

    @mx3.k1(resType = 2)
    public String bgImageUrl;

    @mx3.k1(resType = 2)
    public String bgImageUrlDark;

    /* renamed from: c */
    public String f375060c;

    @mx3.k1(resType = 5)
    public AdClickActionInfo clickActionInfo;

    /* renamed from: d */
    public float f375061d;

    /* renamed from: e */
    public float f375062e;

    /* renamed from: f */
    public float f375063f;

    /* renamed from: g */
    public int f375064g;

    /* renamed from: h */
    public int f375065h;

    /* renamed from: i */
    public int f375066i;

    @mx3.k1(resType = 2)
    public String iconUrl;

    @mx3.k1(resType = 2)
    public String iconUrlDark;

    /* renamed from: j */
    public int f375067j;

    /* renamed from: k */
    public int f375068k;

    /* renamed from: l */
    public int f375069l;

    /* renamed from: m */
    public boolean f375070m = true;

    public static y0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdTagButtonInfo");
        y0 y0Var = new y0();
        String str2 = (String) map.get(str + ".bgImageUrl");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        y0Var.bgImageUrl = str2;
        String str3 = (String) map.get(str + ".bgImageUrlDark");
        if (str3 == null) {
            str3 = "";
        }
        y0Var.bgImageUrlDark = str3;
        String str4 = (String) map.get(str + ".iconUrl");
        if (str4 == null) {
            str4 = "";
        }
        y0Var.iconUrl = str4;
        String str5 = (String) map.get(str + ".iconUrlDark");
        if (str5 == null) {
            str5 = "";
        }
        y0Var.iconUrlDark = str5;
        String str6 = (String) map.get(str + ".title");
        if (str6 == null) {
            str6 = "";
        }
        y0Var.f375058a = str6;
        if (TextUtils.isEmpty(y0Var.bgImageUrlDark) && !TextUtils.isEmpty(y0Var.bgImageUrl)) {
            y0Var.bgImageUrlDark = y0Var.bgImageUrl;
            m2.s("AdTagButtonInfo", "bgImageUrlDark is empty", null);
        }
        if (TextUtils.isEmpty(y0Var.bgImageUrl) && !TextUtils.isEmpty(y0Var.bgImageUrlDark)) {
            y0Var.bgImageUrl = y0Var.bgImageUrlDark;
            m2.s("AdTagButtonInfo", "bgImageUrl is empty", null);
        }
        if (TextUtils.isEmpty(y0Var.iconUrlDark) && !TextUtils.isEmpty(y0Var.iconUrl)) {
            y0Var.iconUrlDark = y0Var.iconUrl;
            m2.s("AdTagButtonInfo", "iconUrlDark is empty", null);
        }
        if (TextUtils.isEmpty(y0Var.iconUrl) && !TextUtils.isEmpty(y0Var.iconUrlDark)) {
            y0Var.iconUrl = y0Var.iconUrlDark;
            m2.s("AdTagButtonInfo", "iconUrl is empty", null);
        }
        String str7 = (String) map.get(str + ".titleColor");
        if (str7 == null) {
            str7 = "";
        }
        y0Var.f375059b = str7;
        String str8 = (String) map.get(str + ".titleColorDark");
        y0Var.f375060c = str8 != null ? str8 : "";
        y0Var.f375061d = x8.B1((String) map.get(str + ".titleColorAlpha"));
        y0Var.f375062e = x8.B1((String) map.get(str + ".titleColorAlphaDark"));
        y0Var.f375064g = x8.D1((String) map.get(str + ".basicRootFontSize"), 0);
        y0Var.f375065h = x8.D1((String) map.get(str + ".basicRemWidth"), 0);
        y0Var.f375066i = x8.D1((String) map.get(str + ".layoutWidth"), 0);
        y0Var.f375067j = x8.D1((String) map.get(str + ".layoutHeight"), 0);
        y0Var.f375068k = (int) mx3.z0.o((double) y0Var.f375066i, 1, y0Var.f375065h, y0Var.f375064g);
        y0Var.f375069l = (int) mx3.z0.o((double) y0Var.f375067j, 1, y0Var.f375065h, y0Var.f375064g);
        y0Var.f375063f = is4.a.b(a3.f181960a, x8.D1((String) map.get(str + ".cornerRadius"), 0));
        if (!map.containsKey(str + ".clickActionInfo")) {
            y0Var.f375070m = false;
        }
        AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str + ".clickActionInfo");
        y0Var.clickActionInfo = adClickActionInfoF;
        adClickActionInfoF.f152819a = 2;
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdTagButtonInfo");
        return y0Var;
    }
}
