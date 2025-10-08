package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public class x0 {

    /* renamed from: a */
    public int f375053a;

    /* renamed from: b */
    public int f375054b;

    /* renamed from: c */
    public String f375055c;

    /* renamed from: d */
    public String f375056d;

    /* renamed from: e */
    public w0 f375057e;

    @mx3.k1(resType = 5)
    public AdClickActionInfo overSlideJumpInfo;

    @mx3.l1
    public List<u0> resInfoList;

    public static x0 b(Map map, String str) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
            return null;
        }
        try {
            x0 x0Var = new x0();
            String str2 = str + ".slideJumpInfo.jumpActionInfo";
            if (map.containsKey(str2)) {
                AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str2);
                adClickActionInfoF.f152819a = 22;
                x0Var.overSlideJumpInfo = adClickActionInfoF;
                String str3 = (String) map.get(str + ".slideJumpInfo.title");
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                x0Var.f375055c = str3;
                String str5 = (String) map.get(str + ".slideJumpInfo.jumpTitle");
                if (str5 != null) {
                    str4 = str5;
                }
                x0Var.f375056d = str4;
            }
            List<u0> listC = c(map, str + ".sliderCardList");
            x0Var.resInfoList = listC;
            int size = ((ArrayList) listC).size();
            x0Var.f375053a = size;
            x0Var.f375054b = size;
            x0Var.f375057e = w0.e(map, str);
            SnsMethodCalculate.markStartTimeMs("isSupportOverSlideJump", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
            boolean z16 = x0Var.overSlideJumpInfo != null;
            SnsMethodCalculate.markEndTimeMs("isSupportOverSlideJump", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
            if (!z16 && (i16 = x0Var.f375053a) > 0 && i16 <= 4) {
                while (x0Var.f375054b < 6) {
                    for (int i17 = 0; i17 < x0Var.f375053a; i17++) {
                        u0 u0Var = x0Var.resInfoList.get(i17);
                        if (u0Var != null) {
                            x0Var.resInfoList.add(u0Var);
                            x0Var.f375054b++;
                        }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
            return x0Var;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
            return null;
        }
    }

    public static List c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseAdSlideFullCardItemInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        String str2 = str + ".sliderCardItem";
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str2);
            String str3 = "";
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String string = sb6.toString();
            if (!map.containsKey(string)) {
                break;
            }
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
            u0 u0Var = null;
            if (bv3.b0.c(map)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
            } else {
                String str4 = (String) map.get(string + ".media.id");
                boolean z16 = x8.f182599a;
                if (str4 == null) {
                    str4 = "";
                }
                if (TextUtils.isEmpty(str4)) {
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
                } else {
                    try {
                        u0 u0Var2 = new u0();
                        String str5 = (String) map.get(string + ".title");
                        if (str5 == null) {
                            str5 = "";
                        }
                        u0Var2.f375034a = str5;
                        String str6 = (String) map.get(string + ".desc");
                        if (str6 == null) {
                            str6 = "";
                        }
                        u0Var2.f375035b = str6;
                        u0Var2.f375036c = x8.B1((String) map.get(string + ".markMaxAlpha"));
                        q84 q84VarC = u0.c(map, string + ".media", i16);
                        u0Var2.f375038e = q84VarC;
                        u0Var2.f375037d = q84VarC.f408100e == 6 ? 1 : 0;
                        AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, string + ".clickActionInfo");
                        u0Var2.clickActionInfo = adClickActionInfoF;
                        adClickActionInfoF.f152819a = 3;
                        u0Var2.buttonInfo = u0.b(map, string + ".buttonInfo");
                        String str7 = (String) map.get(string + ".frontBorderImage");
                        if (str7 == null) {
                            str7 = "";
                        }
                        u0Var2.frontBorderImage = str7;
                        String str8 = (String) map.get(string + ".backBorderImage");
                        if (str8 != null) {
                            str3 = str8;
                        }
                        u0Var2.backBorderImage = str3;
                        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
                        u0Var = u0Var2;
                    } catch (Throwable th6) {
                        m2.e("AdSlideFullCardItemInfo", "parse AdSlideFullCardItemInfo error " + th6.getMessage(), null);
                        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideFullCardItemInfo");
                    }
                }
            }
            if (u0Var == null) {
                break;
            }
            arrayList.add(u0Var);
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parseAdSlideFullCardItemInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        return arrayList;
    }

    public int a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getAdjustPosition", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        int i17 = this.f375053a;
        if (i17 <= 4) {
            i16 %= i17;
        }
        SnsMethodCalculate.markEndTimeMs("getAdjustPosition", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        return i16;
    }
}
