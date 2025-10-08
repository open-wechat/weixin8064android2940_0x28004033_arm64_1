package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public class o {

    /* renamed from: a */
    public ArrayList f374994a;

    /* renamed from: b */
    public String f374995b;

    @mx3.k1(resType = 3)
    public String transitionAnimationUrl;

    public static o a(Map map, String str) {
        String str2;
        String str3;
        ArrayList arrayList;
        int i16;
        String strH0;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$DropCardAnimInfo");
        try {
            str2 = (String) map.get(str + ".transitionAnimationUrl");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            str3 = (String) map.get(str + ".transitionAnimationMD5");
            if (str3 == null) {
                str3 = "";
            }
            arrayList = new ArrayList();
            i16 = 0;
        } catch (Throwable th6) {
            m2.e("AdEggAnimationInfo", "ShakeCardInfo parseFromXml, exp=" + th6.toString(), null);
        }
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".transitionImgInfos.transitionImgInfo");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String string = sb6.toString();
            if (!map.containsKey(string)) {
                break;
            }
            String str4 = (String) map.get(string + ".transitionImg");
            if (str4 == null) {
                str4 = "";
            }
            try {
                String str5 = (String) map.get(string + ".transitionColor");
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = (String) map.get(string + ".transitionColorAlpha");
                if (str6 == null) {
                    str6 = "";
                }
                strH0 = pw3.l0.h0(str5, str6);
            } catch (Exception e16) {
                m2.e("AdEggAnimationInfo", "parseFromXml ShakeCardInfo parse color exp=" + e16.toString(), null);
                strH0 = "";
            }
            if (!TextUtils.isEmpty(str4) || !TextUtils.isEmpty(strH0)) {
                n nVar = new n();
                nVar.f374992a = str4;
                nVar.f374993b = strH0;
                arrayList.add(nVar);
            }
            i16++;
            m2.e("AdEggAnimationInfo", "ShakeCardInfo parseFromXml, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$DropCardAnimInfo");
            return null;
        }
        if (arrayList.size() > 0) {
            o oVar = new o();
            oVar.f374994a = arrayList;
            oVar.transitionAnimationUrl = str2;
            oVar.f374995b = str3;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$DropCardAnimInfo");
            return oVar;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdEggAnimationInfo$DropCardAnimInfo");
        return null;
    }
}
