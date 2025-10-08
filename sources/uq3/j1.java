package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374954a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374955b;

    /* renamed from: c, reason: collision with root package name */
    public final int f374956c;

    public j1(int i16, int i17, String str, String str2, int i18) {
        this.f374954a = str;
        this.f374955b = str2;
        this.f374956c = i18;
    }

    public static final j1 b(Map map, String str) {
        Integer numG;
        Integer numG2;
        Integer numG3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo$Companion");
        j1 j1Var = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo$Companion");
        } else {
            String str2 = (String) map.get(str.concat(".clickActionType"));
            int iIntValue = (str2 == null || (numG3 = wk5.h0.g(str2)) == null) ? 0 : numG3.intValue();
            String str3 = (String) map.get(str.concat(".needUpdateQrUrl"));
            int iIntValue2 = (str3 == null || (numG2 = wk5.h0.g(str3)) == null) ? 0 : numG2.intValue();
            String str4 = (String) map.get(str.concat(".qrExtInfo"));
            String str5 = str4 == null ? "" : str4;
            String str6 = (String) map.get(str.concat(".qrUrl"));
            String str7 = str6 != null ? str6 : "";
            String str8 = (String) map.get(str.concat(".qrResultType"));
            j1Var = new j1(iIntValue, iIntValue2, str5, str7, (str8 == null || (numG = wk5.h0.g(str8)) == null) ? 0 : numG.intValue());
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo");
        return j1Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getQrUrl", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getQrUrl", "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo");
        return this.f374955b;
    }
}
