package rr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class t {
    public t(kotlin.jvm.internal.i iVar) {
    }

    public final u a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$Companion");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$Companion");
            return null;
        }
        u uVar = new u();
        int iE = pw3.m0.e((String) map.get(str.concat(".titleColorAvailable")), 0);
        SnsMethodCalculate.markStartTimeMs("setTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        uVar.f348842a = iE;
        SnsMethodCalculate.markEndTimeMs("setTitleColorAvailable", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        int iE2 = pw3.m0.e((String) map.get(str.concat(".titleColorAvailableDark")), 0);
        SnsMethodCalculate.markStartTimeMs("setTitleColorAvailableDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        uVar.f348843b = iE2;
        SnsMethodCalculate.markEndTimeMs("setTitleColorAvailableDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        int iE3 = pw3.m0.e((String) map.get(str.concat(".titleColorPicked")), 0);
        SnsMethodCalculate.markStartTimeMs("setTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        uVar.f348844c = iE3;
        SnsMethodCalculate.markEndTimeMs("setTitleColorPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        int iE4 = pw3.m0.e((String) map.get(str.concat(".titleColorPickedDark")), 0);
        SnsMethodCalculate.markStartTimeMs("setTitleColorPickedDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        uVar.f348845d = iE4;
        SnsMethodCalculate.markEndTimeMs("setTitleColorPickedDark", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo");
        String str2 = (String) map.get(str.concat(".backgroundImageUrl"));
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        uVar.backgroundImageUrl = str2;
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".cardItems.cardItem");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String string = sb6.toString();
            if (!map.containsKey(string)) {
                break;
            }
            s sVar = new s();
            String str3 = (String) map.get(string + ".imageUrl");
            if (str3 == null) {
                str3 = "";
            }
            sVar.imageUrl = str3;
            String str4 = (String) map.get(string + ".title");
            if (str4 == null) {
                str4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            sVar.f348836a = str4;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            String str5 = (String) map.get(string + ".cardId");
            if (str5 == null) {
                str5 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            sVar.f348837b = str5;
            SnsMethodCalculate.markEndTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            SnsMethodCalculate.markStartTimeMs("setXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            sVar.f348839d = i16;
            SnsMethodCalculate.markEndTimeMs("setXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
            String strB = sVar.b();
            if (strB == null || strB.length() == 0) {
                m2.e("RandomPickCardInfo", "cardId==null", null);
            } else {
                uVar.cardItemList.add(sVar);
            }
            if (uVar.cardItemList.size() >= 5) {
                break;
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$Companion");
        return uVar;
    }
}
