package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class g0 {

    /* renamed from: a */
    public String f374908a;

    /* renamed from: b */
    public String f374909b;

    /* renamed from: c */
    public String f374910c;

    /* renamed from: d */
    public String f374911d;

    /* renamed from: e */
    public List f374912e;

    /* renamed from: f */
    public List f374913f;

    public static g0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
            return null;
        }
        try {
            String str2 = (String) map.get(str + ".finderEncryptedTopicId");
            String str3 = (String) map.get(str + ".finderTopicName");
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                g0 g0Var = new g0();
                g0Var.f374908a = str2;
                g0Var.f374909b = str3;
                String str4 = (String) map.get(str + ".finderTopicTitle");
                boolean z16 = x8.f182599a;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                g0Var.f374910c = str4;
                String str6 = (String) map.get(str + ".relationText");
                if (str6 != null) {
                    str5 = str6;
                }
                g0Var.f374911d = str5;
                g0Var.f374912e = c(map, str + ".relationAvatarList");
                g0Var.f374913f = b(map, str + ".finderTopicResList");
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
                return g0Var;
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
            return null;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
            return null;
        }
    }

    public static List b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFinderTopicResInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
        h0 h0VarB = h0.b(map, str + ".finderTopicResInfo");
        if (h0VarB == null) {
            SnsMethodCalculate.markEndTimeMs("parseFinderTopicResInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
            return null;
        }
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(h0VarB);
        for (int i16 = 1; i16 < 5; i16++) {
            h0 h0VarB2 = h0.b(map, str + ".finderTopicResInfo" + i16);
            if (h0VarB2 == null) {
                break;
            }
            arrayList.add(h0VarB2);
        }
        SnsMethodCalculate.markEndTimeMs("parseFinderTopicResInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
        return arrayList;
    }

    public static List c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseRelationAvatar", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
        String str2 = (String) map.get(str + ".avatar");
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("parseRelationAvatar", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
            return null;
        }
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(str2);
        int i16 = 1;
        while (true) {
            if (TextUtils.isEmpty((CharSequence) map.get(str + ".avatar" + i16)) || i16 >= 10) {
                break;
            }
            arrayList.add((String) map.get(str + ".avatar" + i16));
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parseRelationAvatar", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderTopicInfo");
        return arrayList;
    }
}
