package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public String f374923a;

    /* renamed from: b, reason: collision with root package name */
    public String f374924b;

    /* renamed from: c, reason: collision with root package name */
    public String f374925c;

    /* renamed from: d, reason: collision with root package name */
    public String f374926d;

    /* renamed from: e, reason: collision with root package name */
    public String f374927e;

    /* renamed from: f, reason: collision with root package name */
    public float f374928f;

    /* renamed from: g, reason: collision with root package name */
    public String f374929g;

    /* renamed from: h, reason: collision with root package name */
    public int f374930h;

    /* renamed from: i, reason: collision with root package name */
    public q84 f374931i;

    /* renamed from: j, reason: collision with root package name */
    public String f374932j;

    public static h0 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
            return null;
        }
        String str2 = (String) map.get(str + ".media.id");
        boolean z16 = x8.f182599a;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
            return null;
        }
        try {
            h0 h0Var = new h0();
            String str4 = (String) map.get(str + ".avatar");
            if (str4 == null) {
                str4 = "";
            }
            h0Var.f374923a = str4;
            String str5 = (String) map.get(str + ".nickname");
            if (str5 == null) {
                str5 = "";
            }
            h0Var.f374924b = str5;
            String str6 = (String) map.get(str + ".tag");
            if (str6 == null) {
                str6 = "";
            }
            h0Var.f374925c = str6;
            String str7 = (String) map.get(str + ".desc");
            if (str7 == null) {
                str7 = "";
            }
            h0Var.f374926d = str7;
            String str8 = (String) map.get(str + ".barBgColor");
            if (str8 == null) {
                str8 = "";
            }
            h0Var.f374927e = str8;
            h0Var.f374928f = x8.B1((String) map.get(str + ".barBgAlpha"));
            String str9 = (String) map.get(str + ".duration");
            if (str9 == null) {
                str9 = "";
            }
            h0Var.f374929g = str9;
            q84 q84VarC = c(map, str + ".media");
            h0Var.f374931i = q84VarC;
            h0Var.f374930h = q84VarC.f408100e == 6 ? 1 : 0;
            String str10 = (String) map.get(str + ".finderType");
            if (str10 != null) {
                str3 = str10;
            }
            h0Var.f374932j = str3;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
            return h0Var;
        } catch (Throwable th6) {
            m2.e("AdFinderTopicResInfo", "parse AdFinderTopicResInfo error " + th6.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
            return null;
        }
    }

    public static q84 c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
        q84 q84Var = new q84();
        String str2 = (String) map.get(str + ".id");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        q84Var.f408099d = str2;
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
        SnsMethodCalculate.markEndTimeMs("parseMediaObj", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
        return q84Var;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
        boolean z16 = this.f374930h == 1;
        SnsMethodCalculate.markEndTimeMs("isSight", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicResInfo");
        return z16;
    }
}
