package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public List f375032a;

    @mx3.k1(resType = 2)
    public String iconUrl;

    public static t0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
            return null;
        }
        try {
            String str2 = (String) map.get(str + ".iconUrl");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            List listB = b(map, str + ".textList");
            if (!bv3.b0.b(listB)) {
                t0 t0Var = new t0();
                t0Var.iconUrl = str2;
                t0Var.f375032a = listB;
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
                return t0Var;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
        return null;
    }

    public static List b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseRollTextList", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
        ArrayList arrayList = new ArrayList();
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parseRollTextList", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
            return arrayList;
        }
        String str2 = str + ".text";
        int i16 = 0;
        String str3 = str2;
        while (true) {
            if (i16 > 0) {
                str3 = str2 + i16;
            }
            if (!map.containsKey(str3)) {
                SnsMethodCalculate.markEndTimeMs("parseRollTextList", "com.tencent.mm.plugin.sns.ad.adxml.AdRollInfo");
                return arrayList;
            }
            String str4 = (String) map.get(str3);
            if (!x8.K0(str4)) {
                arrayList.add(str4);
            }
            i16++;
        }
    }
}
