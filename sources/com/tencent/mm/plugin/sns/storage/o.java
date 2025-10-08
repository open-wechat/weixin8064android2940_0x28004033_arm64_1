package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public class o {

    /* renamed from: a */
    public String f156347a;

    @mx3.k1(resType = 5)
    public AdClickActionInfo adSelectCardClickInfoLeft;

    @mx3.k1(resType = 5)
    public AdClickActionInfo adSelectCardClickInfoRight;

    /* renamed from: b */
    public String f156348b;

    public o(ADXml aDXml) {
    }

    public void a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdSelectInfo");
        String str2 = str + ".leftBtnClickActionInfo";
        if (map.containsKey(str2)) {
            AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str2);
            this.adSelectCardClickInfoLeft = adClickActionInfoF;
            adClickActionInfoF.f152819a = 5;
        }
        String str3 = str + ".rightBtnClickActionInfo";
        if (map.containsKey(str3)) {
            AdClickActionInfo adClickActionInfoF2 = AdClickActionInfo.f(map, str3);
            this.adSelectCardClickInfoRight = adClickActionInfoF2;
            adClickActionInfoF2.f152819a = 6;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdSelectInfo");
    }
}
