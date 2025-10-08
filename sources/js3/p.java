package js3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import mx3.z0;

/* loaded from: classes4.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final q a(Map map, String str, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo$Companion");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo$Companion");
            return null;
        }
        String str2 = (String) map.get(str.concat(".cardId"));
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo$Companion");
            return null;
        }
        q qVar = new q();
        boolean z17 = x8.D1((String) map.get(str.concat(".isDefaultCard")), 0) == 1;
        SnsMethodCalculate.markStartTimeMs("setDefaultCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283985e = z17;
        SnsMethodCalculate.markEndTimeMs("setDefaultCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        SnsMethodCalculate.markStartTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283981a = str2;
        SnsMethodCalculate.markEndTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        String str3 = (String) map.get(str.concat(".preTitle"));
        if (str3 == null) {
            str3 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTopTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283982b = str3;
        SnsMethodCalculate.markEndTimeMs("setTopTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        String str4 = (String) map.get(str.concat(".title"));
        if (str4 == null) {
            str4 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283983c = str4;
        SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        String str5 = (String) map.get(str.concat(".desc"));
        if (str5 == null) {
            str5 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283984d = str5;
        SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        String str6 = (String) map.get(str.concat(".preTitleTextColor"));
        if (str6 == null) {
            str6 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setTopTitleTextColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283986f = str6;
        SnsMethodCalculate.markEndTimeMs("setTopTitleTextColor", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        int iD1 = x8.D1((String) map.get(str.concat(".bulletCommentsType")), 0);
        SnsMethodCalculate.markStartTimeMs("setBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        qVar.f283990j = iD1;
        SnsMethodCalculate.markEndTimeMs("setBulletCommentsType", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
        int i26 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".componentItem");
            sb6.append(i26 == 0 ? "" : Integer.valueOf(i26));
            nx3.d0 d0VarI = z0.i(map, sb6.toString(), i16, i17, i18, i19);
            if (d0VarI == null) {
                SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo$Companion");
                return qVar;
            }
            d0VarI.f315127g = 0.0f;
            d0VarI.f315126f = 0.0f;
            d0VarI.f315128h = 0.0f;
            d0VarI.f315129i = 0.0f;
            int i27 = d0VarI.f315134q;
            if (i27 == 21) {
                SnsMethodCalculate.markStartTimeMs("setBtnCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                qVar.f283989i = d0VarI;
                SnsMethodCalculate.markEndTimeMs("setBtnCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
            } else if (i27 == 41) {
                SnsMethodCalculate.markStartTimeMs("setImgCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                qVar.f283987g = d0VarI;
                SnsMethodCalculate.markEndTimeMs("setImgCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
            } else if (i27 == 142) {
                SnsMethodCalculate.markStartTimeMs("setVideoCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                qVar.f283988h = d0VarI;
                SnsMethodCalculate.markEndTimeMs("setVideoCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
            }
            i26++;
        }
    }
}
