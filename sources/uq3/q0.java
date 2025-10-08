package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class q0 {

    /* renamed from: a, reason: collision with root package name */
    public int f375003a;

    /* renamed from: b, reason: collision with root package name */
    public String f375004b;

    /* renamed from: c, reason: collision with root package name */
    public String f375005c;

    /* renamed from: d, reason: collision with root package name */
    public String f375006d;

    /* renamed from: e, reason: collision with root package name */
    public List f375007e;

    /* renamed from: f, reason: collision with root package name */
    public List f375008f;

    /* renamed from: g, reason: collision with root package name */
    public List f375009g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f375010h;

    /* renamed from: i, reason: collision with root package name */
    public float f375011i;

    /* renamed from: j, reason: collision with root package name */
    public float f375012j;

    @mx3.l1
    public List<p0> likeAnimIconList;

    public static q0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return null;
        }
        String str2 = (String) map.get(str + ".liveType");
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return null;
        }
        try {
            q0 q0Var = new q0();
            q0Var.f375003a = x8.D1(str2, 0);
            String str3 = (String) map.get(str + ".liveParams");
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            q0Var.f375004b = str3;
            String str5 = (String) map.get(str + ".finderUsername");
            if (str5 == null) {
                str5 = "";
            }
            q0Var.f375005c = str5;
            String str6 = (String) map.get(str + ".finderLiveId");
            if (str6 != null) {
                str4 = str6;
            }
            q0Var.f375006d = str4;
            q0Var.f375007e = b(map, str + ".pendingDescList");
            q0Var.f375008f = b(map, str + ".livingDescList");
            q0Var.f375009g = b(map, str + ".endDescList");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".showLikeAnimation");
            q0Var.f375010h = x8.D1((String) map.get(sb6.toString()), 0) > 0;
            q0Var.f375011i = x8.B1((String) map.get(str + ".likeAnimationInterval"));
            q0Var.f375012j = x8.B1((String) map.get(str + ".likeAnimationScale"));
            q0Var.likeAnimIconList = c(map, str + ".liveCheerIconList");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return q0Var;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return null;
        }
    }

    public static List b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseDescList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parseDescList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return null;
        }
        String str2 = (String) map.get(str + ".descText");
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("parseDescList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        int i16 = 1;
        while (true) {
            String str3 = (String) map.get(str + ".descText" + i16);
            if (str3 == null) {
                SnsMethodCalculate.markEndTimeMs("parseDescList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
                return arrayList;
            }
            arrayList.add(str3);
            i16++;
        }
    }

    public static List c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseLikeIconList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
        ArrayList arrayList = new ArrayList();
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parseLikeIconList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
            return arrayList;
        }
        String str2 = str + ".iconInfo";
        int i16 = 0;
        while (map.containsKey(str2)) {
            String str3 = (String) map.get(str2 + ".iconUrl");
            boolean z16 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            int iD1 = x8.D1((String) map.get(str2 + ".sampleRate"), 0);
            if (!TextUtils.isEmpty(str3) && iD1 > 0 && iD1 <= 100) {
                p0 p0Var = new p0();
                p0Var.iconUrl = str3;
                p0Var.f375001a = iD1;
                arrayList.add(p0Var);
            }
            i16++;
            str2 = str + ".iconInfo" + i16;
        }
        SnsMethodCalculate.markEndTimeMs("parseLikeIconList", "com.tencent.mm.plugin.sns.ad.adxml.AdLiveInfo");
        return arrayList;
    }
}
