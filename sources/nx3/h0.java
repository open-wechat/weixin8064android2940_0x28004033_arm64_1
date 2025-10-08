package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h0 extends d0 {
    public int F;
    public int G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f315152J;
    public String K;
    public String L;
    public String M;
    public String N;
    public float P;

    public static final h0 c(Map map, String str, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo$Companion");
        h0 h0Var = new h0();
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo$Companion");
        } else {
            try {
                int iE = pw3.m0.e((String) map.get(str.concat(".fontColorNormal")), 0);
                SnsMethodCalculate.markStartTimeMs("setFontColorNormal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.F = iE;
                SnsMethodCalculate.markEndTimeMs("setFontColorNormal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                int iE2 = pw3.m0.e((String) map.get(str.concat(".fontColorSpecial")), 0);
                SnsMethodCalculate.markStartTimeMs("setFontColorSpecial", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.G = iE2;
                SnsMethodCalculate.markEndTimeMs("setFontColorSpecial", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str2 = (String) map.get(str.concat(".unlockPrefix"));
                boolean z16 = x8.f182599a;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setUnlockPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.H = str2;
                SnsMethodCalculate.markEndTimeMs("setUnlockPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str4 = (String) map.get(str.concat(".redundantPrefix"));
                if (str4 == null) {
                    str4 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setRedundantPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.I = str4;
                SnsMethodCalculate.markEndTimeMs("setRedundantPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str5 = (String) map.get(str.concat(".collectedPrefix"));
                if (str5 == null) {
                    str5 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setCollectedPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.f315152J = str5;
                SnsMethodCalculate.markEndTimeMs("setCollectedPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str6 = (String) map.get(str.concat(".commonSuffix"));
                if (str6 == null) {
                    str6 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setCommonSuffix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.K = str6;
                SnsMethodCalculate.markEndTimeMs("setCommonSuffix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str7 = (String) map.get(str.concat(".specialPrefix"));
                if (str7 == null) {
                    str7 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setSpecialPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.L = str7;
                SnsMethodCalculate.markEndTimeMs("setSpecialPrefix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str8 = (String) map.get(str.concat(".specialSuffix"));
                if (str8 == null) {
                    str8 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setSpecialSuffix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.M = str8;
                SnsMethodCalculate.markEndTimeMs("setSpecialSuffix", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                String str9 = (String) map.get(str.concat(".allCollectedTitle"));
                if (str9 != null) {
                    str3 = str9;
                }
                SnsMethodCalculate.markStartTimeMs("setAllCollectedTitle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.N = str3;
                SnsMethodCalculate.markEndTimeMs("setAllCollectedTitle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                float fN = mx3.z0.n(19.0d, 375);
                SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
                h0Var.P = fN;
                SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
            } catch (Exception e16) {
                m2.e("AdLandingPageComponentRandomPickCardTitleInfo", "parseFromXml exp is " + e16, null);
            }
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
        return h0Var;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getFontColorNormal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
        int i16 = this.F;
        SnsMethodCalculate.markEndTimeMs("getFontColorNormal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageComponentRandomPickCardTitleInfo");
        return i16;
    }
}
