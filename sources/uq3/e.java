package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f374883a;

    /* renamed from: b, reason: collision with root package name */
    public final List f374884b;

    public e(Integer num, List list) {
        this.f374883a = num;
        this.f374884b = list;
    }

    public static final e a(g gVar) {
        SnsMethodCalculate.markStartTimeMs("createFromAdConsultInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
        SnsMethodCalculate.markStartTimeMs("createFromAdConsultInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
        e eVar = (gVar == null || !gVar.c()) ? null : new e(3000, ph5.c0.k(gVar));
        SnsMethodCalculate.markEndTimeMs("createFromAdConsultInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("createFromAdConsultInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
        return eVar;
    }

    public static final e b(Map map, String str) {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
        e eVar = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
        } else {
            Integer numValueOf = Integer.valueOf(x8.D1((String) map.get(str.concat(".firstAnimInterval")), 3000));
            String strConcat = str.concat(".adConsultBarInfoList");
            SnsMethodCalculate.markStartTimeMs("parseAdConsultInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
            if (strConcat == null) {
                arrayList = new ArrayList();
                SnsMethodCalculate.markEndTimeMs("parseAdConsultInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
            } else {
                ArrayList arrayList2 = new ArrayList();
                int i16 = 0;
                while (true) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strConcat);
                    sb6.append(".adConsultBarInfo");
                    sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                    String string = sb6.toString();
                    if (!map.containsKey(string)) {
                        break;
                    }
                    g gVarA = g.f374896k.a(map, string);
                    if (gVarA != null && gVarA.c()) {
                        arrayList2.add(gVarA);
                    }
                    i16++;
                }
                SnsMethodCalculate.markEndTimeMs("parseAdConsultInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
                arrayList = arrayList2;
            }
            eVar = new e(numValueOf, arrayList);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
        return eVar;
    }
}
