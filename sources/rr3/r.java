package rr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Map;
import mx3.k1;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public String f348823a;

    /* renamed from: b, reason: collision with root package name */
    public String f348824b;

    /* renamed from: c, reason: collision with root package name */
    public int f348825c;

    @k1
    public u cardInfo;

    /* renamed from: d, reason: collision with root package name */
    public String f348826d;

    /* renamed from: e, reason: collision with root package name */
    public int f348827e;

    /* renamed from: f, reason: collision with root package name */
    public int f348828f;

    /* renamed from: g, reason: collision with root package name */
    public String f348829g;

    /* renamed from: h, reason: collision with root package name */
    public int f348830h;

    /* renamed from: i, reason: collision with root package name */
    public String f348831i;

    /* renamed from: j, reason: collision with root package name */
    public int f348832j;

    /* renamed from: k, reason: collision with root package name */
    public int f348833k;

    /* renamed from: l, reason: collision with root package name */
    public String f348834l;

    /* renamed from: m, reason: collision with root package name */
    public String f348835m = "";

    @k1(flag = 4, resType = 2)
    public String titleIconUrl;

    public static final r c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        SnsMethodCalculate.markStartTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo$Companion");
        r rVar = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo$Companion");
        } else {
            r rVar2 = new r();
            String str2 = (String) map.get(str.concat(".title"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348823a = str2;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str3 = (String) map.get(str.concat(".introduceTitle"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setIntroduceTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348824b = str3;
            SnsMethodCalculate.markEndTimeMs("setIntroduceTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str4 = (String) map.get(str.concat(".titleIconUrl"));
            if (str4 == null) {
                str4 = "";
            }
            rVar2.titleIconUrl = str4;
            String str5 = (String) map.get(str.concat(".titleColor"));
            if (str5 == null) {
                str5 = "";
            }
            int iE = pw3.m0.e(str5, 0);
            SnsMethodCalculate.markStartTimeMs("setTitleColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348825c = iE;
            SnsMethodCalculate.markEndTimeMs("setTitleColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str6 = (String) map.get(str.concat(".desc"));
            if (str6 == null) {
                str6 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348826d = str6;
            SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str7 = (String) map.get(str.concat(".descColor"));
            if (str7 == null) {
                str7 = "";
            }
            int iE2 = pw3.m0.e(str7, 0);
            SnsMethodCalculate.markStartTimeMs("setDescColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348827e = iE2;
            SnsMethodCalculate.markEndTimeMs("setDescColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str8 = (String) map.get(str.concat(".descColorDark"));
            if (str8 == null) {
                str8 = "";
            }
            int iE3 = pw3.m0.e(str8, 0);
            SnsMethodCalculate.markStartTimeMs("setDescColorDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348828f = iE3;
            SnsMethodCalculate.markEndTimeMs("setDescColorDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str9 = (String) map.get(str.concat(".doneTitle"));
            if (str9 == null) {
                str9 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setDoneTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348829g = str9;
            SnsMethodCalculate.markEndTimeMs("setDoneTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str10 = (String) map.get(str.concat(".doneTitleColor"));
            if (str10 == null) {
                str10 = "";
            }
            int iE4 = pw3.m0.e(str10, 0);
            SnsMethodCalculate.markStartTimeMs("setDoneTitleColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348830h = iE4;
            SnsMethodCalculate.markEndTimeMs("setDoneTitleColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str11 = (String) map.get(str.concat(".doneDesc"));
            if (str11 == null) {
                str11 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348831i = str11;
            SnsMethodCalculate.markEndTimeMs("setDoneDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str12 = (String) map.get(str.concat(".doneDescColor"));
            if (str12 == null) {
                str12 = "";
            }
            int iE5 = pw3.m0.e(str12, 0);
            SnsMethodCalculate.markStartTimeMs("setDoneDescColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348832j = iE5;
            SnsMethodCalculate.markEndTimeMs("setDoneDescColor", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str13 = (String) map.get(str.concat(".doneDescColorDark"));
            if (str13 == null) {
                str13 = "";
            }
            int iE6 = pw3.m0.e(str13, 0);
            SnsMethodCalculate.markStartTimeMs("setDoneDescColorDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348833k = iE6;
            SnsMethodCalculate.markEndTimeMs("setDoneDescColorDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            String str14 = (String) map.get(str.concat(".numberRequestParams"));
            String str15 = str14 != null ? str14 : "";
            SnsMethodCalculate.markStartTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            rVar2.f348834l = str15;
            SnsMethodCalculate.markEndTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
            u uVarA = u.f348841e.a(map, str.concat(".cardsInfo"));
            rVar2.cardInfo = uVarA;
            List<s> list = uVarA != null ? uVarA.cardItemList : null;
            if (list == null || list.isEmpty()) {
                SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo$Companion");
            } else {
                SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo$Companion");
                rVar = rVar2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        return rVar;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        String str = this.f348826d;
        SnsMethodCalculate.markEndTimeMs("getDesc", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getIntroduceTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        String str = this.f348824b;
        SnsMethodCalculate.markEndTimeMs("getIntroduceTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        return str;
    }

    public final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("setEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f348835m = str;
        SnsMethodCalculate.markEndTimeMs("setEggCanvasPageId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardAdInfo");
    }
}
