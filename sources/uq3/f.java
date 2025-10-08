package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final g a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo$Companion");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo$Companion");
            return null;
        }
        g gVar = new g();
        String str2 = (String) map.get(str.concat(".title"));
        if (str2 == null) {
            str2 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374898a = str2;
        SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str3 = (String) map.get(str.concat(".titleColor.color"));
        if (str3 == null) {
            str3 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTitleColor", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374899b = str3;
        SnsMethodCalculate.markEndTimeMs("setTitleColor", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str4 = (String) map.get(str.concat(".titleColor.colorDark"));
        if (str4 == null) {
            str4 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTitleColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374900c = str4;
        SnsMethodCalculate.markEndTimeMs("setTitleColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str5 = (String) map.get(str.concat(".consultText"));
        if (str5 == null) {
            str5 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setConsultText", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374901d = str5;
        SnsMethodCalculate.markEndTimeMs("setConsultText", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str6 = (String) map.get(str.concat(".consultTextColor.color"));
        if (str6 == null) {
            str6 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setConsultTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374902e = str6;
        SnsMethodCalculate.markEndTimeMs("setConsultTextColor", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str7 = (String) map.get(str.concat(".consultTextColor.colorDark"));
        if (str7 == null) {
            str7 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setConsultTextColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        gVar.f374903f = str7;
        SnsMethodCalculate.markEndTimeMs("setConsultTextColorDark", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str8 = (String) map.get(str.concat(".iconLight"));
        if (str8 == null) {
            str8 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setIconUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        com.tencent.mm.plugin.sns.storage.c1 c1Var = gVar.f374904g;
        ki5.v[] vVarArr = g.f374897l;
        ((com.tencent.mm.plugin.sns.storage.n0) c1Var).b(gVar, vVarArr[0], str8);
        SnsMethodCalculate.markEndTimeMs("setIconUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str9 = (String) map.get(str.concat(".iconDark"));
        String str10 = str9 != null ? str9 : "";
        SnsMethodCalculate.markStartTimeMs("setIconDarkUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        ((com.tencent.mm.plugin.sns.storage.n0) gVar.f374905h).b(gVar, vVarArr[1], str10);
        SnsMethodCalculate.markEndTimeMs("setIconDarkUrl", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str.concat(".titleJumpActionInfo"));
        SnsMethodCalculate.markStartTimeMs("setTitleJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        ((com.tencent.mm.plugin.sns.storage.h0) gVar.f374906i).b(gVar, vVarArr[2], adClickActionInfoF);
        SnsMethodCalculate.markEndTimeMs("setTitleJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        AdClickActionInfo adClickActionInfoF2 = AdClickActionInfo.f(map, str.concat(".consultButtonJumpActionInfo"));
        SnsMethodCalculate.markStartTimeMs("setConsultButtonJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        ((com.tencent.mm.plugin.sns.storage.h0) gVar.f374907j).b(gVar, vVarArr[3], adClickActionInfoF2);
        SnsMethodCalculate.markEndTimeMs("setConsultButtonJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo$Companion");
        return gVar;
    }
}
