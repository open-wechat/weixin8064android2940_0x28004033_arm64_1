package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public String f375046a;

    /* renamed from: b, reason: collision with root package name */
    public String f375047b;

    /* renamed from: c, reason: collision with root package name */
    public String f375048c;

    /* renamed from: d, reason: collision with root package name */
    public String f375049d;

    /* renamed from: e, reason: collision with root package name */
    public String f375050e;

    /* renamed from: f, reason: collision with root package name */
    public String f375051f;

    /* renamed from: g, reason: collision with root package name */
    public String f375052g;

    public static x a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderFollowInfo");
        if (map == null || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderFollowInfo");
            return null;
        }
        x xVar = new x();
        String str2 = (String) map.get(str + ".finderUsername");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        xVar.f375046a = str2;
        String str3 = (String) map.get(str + ".finderAvatar");
        if (str3 == null) {
            str3 = "";
        }
        xVar.f375047b = str3;
        String str4 = (String) map.get(str + ".finderNickname");
        if (str4 == null) {
            str4 = "";
        }
        xVar.f375048c = str4;
        String str5 = (String) map.get(str + ".finderDesc");
        if (str5 == null) {
            str5 = "";
        }
        xVar.f375049d = str5;
        String str6 = (String) map.get(str + ".finderFollowingBtnTitle");
        if (str6 == null) {
            str6 = "";
        }
        xVar.f375050e = str6;
        String str7 = (String) map.get(str + ".finderExportId");
        if (str7 == null) {
            str7 = "";
        }
        xVar.f375051f = str7;
        String str8 = (String) map.get(str + ".finderObjectNonceId");
        xVar.f375052g = str8 != null ? str8 : "";
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderFollowInfo");
        return xVar;
    }
}
