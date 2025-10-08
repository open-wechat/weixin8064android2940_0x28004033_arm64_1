package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public final uq3.r a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parsePagInfoFromXml", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion");
        if (map != null && !map.isEmpty()) {
            boolean z16 = true;
            if (!(str == null || str.length() == 0)) {
                if (!map.containsKey(str)) {
                    SnsMethodCalculate.markEndTimeMs("parsePagInfoFromXml", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion");
                    return null;
                }
                uq3.r rVar = new uq3.r();
                String str2 = (String) map.get(str + ".pagUrl");
                boolean z17 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                rVar.pagUrl = str2;
                String str3 = (String) map.get(str + ".pagMD5");
                rVar.f375013a = str3 != null ? str3 : "";
                rVar.f375014b = x8.D1((String) map.get(str + ".width"), 0);
                rVar.f375015c = x8.D1((String) map.get(str + ".height"), 0);
                String str4 = rVar.pagUrl;
                if (!(str4 == null || str4.length() == 0)) {
                    String str5 = rVar.f375013a;
                    if (str5 != null && str5.length() != 0) {
                        z16 = false;
                    }
                    if (!z16 && rVar.f375014b > 0 && rVar.f375015c > 0) {
                        SnsMethodCalculate.markEndTimeMs("parsePagInfoFromXml", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion");
                        return rVar;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("parsePagInfoFromXml", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion");
                return null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parsePagInfoFromXml", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion");
        return null;
    }
}
