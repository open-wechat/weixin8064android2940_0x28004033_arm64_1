package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public int f375041a;

    /* renamed from: b, reason: collision with root package name */
    public u f375042b;

    @mx3.k1
    public o dropCardAnimInfo;

    @mx3.k1
    public p flyingFlipInfo;

    @mx3.k1
    public q hugeDiskAnimInfo;

    @mx3.k1
    public s pagThemeAnimInfo;

    @mx3.k1
    public t randomSpriteAnimInfo;

    @mx3.k1
    public v twistCardAnimInfo;

    /* JADX WARN: Removed duplicated region for block: B:85:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static uq3.w a(java.util.Map r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uq3.w.a(java.util.Map, java.lang.String):uq3.w");
    }

    public static w b(Map map, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
            return null;
        }
        if (i16 == 2) {
            String str2 = str + ".adCanvasInfo.eggAnimationInfo";
            if (map.containsKey(str2)) {
                w wVarA = a(map, str2);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
                return wVarA;
            }
            String str3 = str + ".adFullCardGestureCanvasInfo.eggAnimationInfo";
            if (map.containsKey(str3)) {
                w wVarA2 = a(map, str3);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
                return wVarA2;
            }
        } else {
            String str4 = str + ".adCanvasInfo.eggAnimationInfo";
            if (map.containsKey(str4)) {
                w wVarA3 = a(map, str4);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
                return wVarA3;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
        return null;
    }

    public static w c(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
            return null;
        }
        w wVarA = a(map, str);
        SnsMethodCalculate.markEndTimeMs("parseFromAdXml", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo");
        return wVarA;
    }
}
