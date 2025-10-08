package wv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.Serializable;
import java.util.Map;
import mx3.k1;

/* loaded from: classes4.dex */
public class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public int f417595d;

    /* renamed from: e, reason: collision with root package name */
    public int f417596e;

    /* renamed from: f, reason: collision with root package name */
    public int f417597f;

    /* renamed from: g, reason: collision with root package name */
    public int f417598g;

    /* renamed from: h, reason: collision with root package name */
    public String f417599h;

    /* renamed from: i, reason: collision with root package name */
    public String f417600i;

    /* renamed from: m, reason: collision with root package name */
    public String f417601m;

    /* renamed from: n, reason: collision with root package name */
    public String f417602n;

    /* renamed from: o, reason: collision with root package name */
    public int f417603o;

    /* renamed from: p, reason: collision with root package name */
    public int f417604p;

    @k1(resType = 3)
    public String simpleTransitionAnimationUrl;

    @k1(resType = 3)
    public String themePAGUrl;

    public static a a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.shakead.AdShakeInfo");
        if (map.containsKey(str)) {
            int iD1 = x8.D1((String) map.get(str + ".shakeStartTime"), 0);
            int iD12 = x8.D1((String) map.get(str + ".shakeEndTime"), 0);
            int iD13 = x8.D1((String) map.get(str + ".coverStartTime"), 0);
            int iD14 = x8.D1((String) map.get(str + ".coverEndTime"), 0);
            if (iD13 == 0) {
                iD13 = iD1;
            }
            if (iD14 == 0) {
                iD14 = iD12;
            }
            if (iD1 >= 0 && iD12 > iD1 && iD14 >= iD13 && iD13 >= iD1 && iD14 <= iD12) {
                String str2 = (String) map.get(str + ".title");
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) map.get(str + ".desc");
                if (str3 == null) {
                    str3 = "";
                }
                a aVar = new a();
                aVar.f417595d = iD1;
                aVar.f417596e = iD12;
                aVar.f417597f = iD13;
                aVar.f417598g = iD14;
                aVar.f417599h = str2;
                aVar.f417600i = str3;
                String str4 = (String) map.get(str + ".simpleTransitionAnimationUrl");
                if (str4 == null) {
                    str4 = "";
                }
                aVar.simpleTransitionAnimationUrl = str4;
                String str5 = (String) map.get(str + ".simpleTransitionAnimationMD5");
                if (str5 == null) {
                    str5 = "";
                }
                aVar.f417601m = str5;
                String str6 = (String) map.get(str + ".themePAGUrl");
                if (str6 == null) {
                    str6 = "";
                }
                aVar.themePAGUrl = str6;
                String str7 = (String) map.get(str + ".themePAGMD5");
                aVar.f417602n = str7 != null ? str7 : "";
                aVar.f417603o = x8.D1((String) map.get(str + ".triggerGForceMin"), 0);
                aVar.f417604p = x8.D1((String) map.get(str + ".triggerGForceMax"), 0);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.shakead.AdShakeInfo");
                return aVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.shakead.AdShakeInfo");
        return null;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.widget.shakead.AdShakeInfo");
        String str = "{shakeStartTime=" + this.f417595d + ", shakeEndTime=" + this.f417596e + ", coverStartTime=" + this.f417597f + ", coverEndTime=" + this.f417598g + ", title=" + this.f417599h + ", desc=" + this.f417600i + ", simpleTransitionAnimationUrl=" + this.simpleTransitionAnimationUrl + ", simpleTransitionAnimationMD5=" + this.f417601m + ", themePAGUrl=" + this.themePAGUrl + ", themePAGMD5=" + this.f417602n + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.widget.shakead.AdShakeInfo");
        return str;
    }
}
