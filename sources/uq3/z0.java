package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: a */
    public final String f375071a;

    /* renamed from: b */
    public final String f375072b;

    /* renamed from: c */
    public final String f375073c;

    @mx3.k1(resType = 5)
    private final AdClickActionInfo clickActionInfo;

    @mx3.k1(resType = 2)
    private final String clickIcon;

    @mx3.k1(resType = 2)
    private final String clickIconDark;

    /* renamed from: d */
    public final String f375074d;

    /* renamed from: e */
    public final String f375075e;

    public z0(String str, String descText, String clickText, String clickTextColor, String str2, AdClickActionInfo adClickActionInfo, String str3, String str4) {
        kotlin.jvm.internal.o.g(descText, "descText");
        kotlin.jvm.internal.o.g(clickText, "clickText");
        kotlin.jvm.internal.o.g(clickTextColor, "clickTextColor");
        this.f375071a = str;
        this.f375072b = descText;
        this.f375073c = clickText;
        this.f375074d = clickTextColor;
        this.f375075e = str2;
        this.clickActionInfo = adClickActionInfo;
        this.clickIcon = str3;
        this.clickIconDark = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final uq3.z0 f(java.util.Map r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uq3.z0.f(java.util.Map, java.lang.String):uq3.z0");
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        return adClickActionInfo;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getClickIcon", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        String str = this.clickIcon;
        SnsMethodCalculate.markEndTimeMs("getClickIcon", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        return str;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getClickIconDark", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        String str = this.clickIconDark;
        SnsMethodCalculate.markEndTimeMs("getClickIconDark", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        return str;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getClickTextColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        SnsMethodCalculate.markEndTimeMs("getClickTextColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        return this.f375075e;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getIcon", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        SnsMethodCalculate.markEndTimeMs("getIcon", "com.tencent.mm.plugin.sns.ad.adxml.AdWeAppGameGiftTagInfo");
        return this.f375071a;
    }
}
