package nr3;

import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class s3 {

    /* renamed from: a */
    public static final Map f313841a = new HashMap();

    public static synchronized boolean a(String str) {
        SnsMethodCalculate.markStartTimeMs("isRelievedBuyWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("isRelievedBuyWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
            return false;
        }
        Map map = f313841a;
        if (!((HashMap) map).containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("isRelievedBuyWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
            return false;
        }
        boolean zBooleanValue = ((Boolean) ((HashMap) map).get(str)).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isRelievedBuyWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        return zBooleanValue;
    }

    public static boolean b(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("isSupportShowWeAppLabel", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("isSupportShowWeAppLabel", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
            return false;
        }
        boolean z16 = aDXml.isCardAd() || aDXml.isCombinedGridAD() || aDXml.isNormalAd();
        SnsMethodCalculate.markEndTimeMs("isSupportShowWeAppLabel", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        return z16;
    }

    public static void c(String str, ImageView imageView, ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("refreshWeAppGuaranteeAuthIcon", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("AdWeAppHelper", "refreshWeAppAuthIcon, weAppUserName==null", null);
            SnsMethodCalculate.markEndTimeMs("refreshWeAppGuaranteeAuthIcon", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
            return;
        }
        imageView.setTag(str);
        SnsMethodCalculate.markStartTimeMs("isExpShowRelievedBuy", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.relievedbuy, 0) == 1;
        SnsMethodCalculate.markEndTimeMs("isExpShowRelievedBuy", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        SnsMethodCalculate.markStartTimeMs("isExpShowFlagshipLabel", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_flagship_store, 0) == 1;
        SnsMethodCalculate.markEndTimeMs("isExpShowFlagshipLabel", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        boolean z18 = z16 || z17;
        boolean zA = a(str);
        boolean z19 = !aDInfo.forbiddenShowRelievedBuy && z18 && zA;
        if (z19) {
            imageView.setVisibility(0);
        } else if (imageView.getVisibility() == 0) {
            imageView.setVisibility(4);
        }
        synchronized (s3.class) {
            try {
                ((HashMap) f313841a).put(str, Boolean.valueOf(z19));
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("refreshWeAppGuaranteeAuthIcon", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
                throw th6;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdWeAppHelper", "refreshWeAppGuaranteeAuthIcon, isExpShowFlagshipLabel=" + z17 + ", isExpShowRelievedBuy=" + z16 + ", isForbid=" + aDInfo.forbiddenShowRelievedBuy + ", cache=" + zA, null);
        if (aDInfo.forbiddenShowRelievedBuy || !z18) {
            SnsMethodCalculate.markEndTimeMs("refreshWeAppGuaranteeAuthIcon", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        } else {
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).ma(str, new r3(imageView, z17, z16));
            SnsMethodCalculate.markEndTimeMs("refreshWeAppGuaranteeAuthIcon", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppHelper");
        }
    }
}
