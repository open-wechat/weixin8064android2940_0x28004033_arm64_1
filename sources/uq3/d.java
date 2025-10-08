package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f374867a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374868b;

    /* renamed from: c, reason: collision with root package name */
    public final String f374869c;

    /* renamed from: d, reason: collision with root package name */
    public final String f374870d;

    /* renamed from: e, reason: collision with root package name */
    public final String f374871e;

    /* renamed from: f, reason: collision with root package name */
    public final String f374872f;

    /* renamed from: g, reason: collision with root package name */
    public final String f374873g;

    /* renamed from: h, reason: collision with root package name */
    public final String f374874h;

    /* renamed from: i, reason: collision with root package name */
    public final String f374875i;

    /* renamed from: j, reason: collision with root package name */
    public final long f374876j;

    /* renamed from: k, reason: collision with root package name */
    public final String f374877k;

    public d(int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j16, String str11) {
        this.f374867a = str;
        this.f374868b = str2;
        this.f374869c = str3;
        this.f374870d = str4;
        this.f374871e = str5;
        this.f374872f = str6;
        this.f374873g = str7;
        this.f374874h = str8;
        this.f374875i = str9;
        this.f374876j = j16;
        this.f374877k = str11;
    }

    public static final d a(Map map, String str) {
        Long lH;
        Integer numG;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo$Companion");
        d dVar = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo$Companion");
        } else {
            String str2 = (String) map.get(str.concat(".clickActionType"));
            int iIntValue = (str2 == null || (numG = wk5.h0.g(str2)) == null) ? 0 : numG.intValue();
            String str3 = (String) map.get(str.concat(".imageUrl"));
            String str4 = str3 == null ? "" : str3;
            String str5 = (String) map.get(str.concat(".iconId"));
            String str6 = str5 == null ? "" : str5;
            String str7 = (String) map.get(str.concat(".customIconDescription"));
            String str8 = str7 == null ? "" : str7;
            String str9 = (String) map.get(str.concat(".sourceFooterData"));
            String str10 = str9 == null ? "" : str9;
            String str11 = (String) map.get(str.concat(".sourceVerifyInfo"));
            String str12 = str11 == null ? "" : str11;
            String str13 = (String) map.get(str.concat(".desc"));
            String str14 = str13 == null ? "" : str13;
            String str15 = (String) map.get(str.concat(".emoticonUrl"));
            String str16 = str15 == null ? "" : str15;
            String str17 = (String) map.get(str.concat(".emoticonMd5"));
            String str18 = str17 == null ? "" : str17;
            String str19 = (String) map.get(str.concat(".videoUrl"));
            String str20 = str19 == null ? "" : str19;
            String str21 = (String) map.get(str.concat(".videoMd5"));
            String str22 = str21 == null ? "" : str21;
            String str23 = (String) map.get(str.concat(".expiredTime"));
            long jLongValue = (str23 == null || (lH = wk5.h0.h(str23)) == null) ? 0L : lH.longValue();
            String str24 = (String) map.get(str.concat(".expiredToast"));
            if (str24 == null) {
                str24 = "";
            }
            dVar = new d(iIntValue, str4, str6, str8, str10, str12, str14, str16, str18, str20, str22, jLongValue, str24);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickToTextStatusUIInfo");
        return dVar;
    }
}
