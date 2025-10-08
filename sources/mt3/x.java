package mt3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class x extends z {

    /* renamed from: d, reason: collision with root package name */
    public static final x f306855d = new x();

    /* renamed from: e, reason: collision with root package name */
    public static final String f306856e = "AdFinderLivingProductModelManager";

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f306857f = new ConcurrentHashMap();

    public static final long g(AdClickActionInfo adClickActionInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        boolean z16 = true;
        boolean z17 = adClickActionInfo != null && adClickActionInfo.f152832g0;
        long j16 = 0;
        x xVar = f306855d;
        if (!z17) {
            m2.j(xVar.d(), "getLivingProductId, snsId=" + str + ", isFinderLiveShowProduct=false", null);
            SnsMethodCalculate.markEndTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
            return 0L;
        }
        xVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.e(xVar.d(), "getLivingProductId, snsId empty", null);
            SnsMethodCalculate.markEndTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        } else {
            w wVar = (w) f306857f.get(str);
            if (wVar != null) {
                SnsMethodCalculate.markStartTimeMs("getProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
                SnsMethodCalculate.markEndTimeMs("getProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
                j16 = wVar.f306851b;
            }
            m2.j(xVar.d(), "getLivingProductId, snsId=" + str + ", productId=" + j16, null);
            SnsMethodCalculate.markEndTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        }
        SnsMethodCalculate.markEndTimeMs("getLivingProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        return j16;
    }

    public static final boolean h(SnsInfo snsInfo) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("isFinderLivingProductAd", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        uq3.c0 c0Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adFinderLiveProductInfo;
        if (c0Var == null) {
            SnsMethodCalculate.markEndTimeMs("isFinderLivingProductAd", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
            return false;
        }
        String strV = pw3.x0.V(snsInfo);
        SnsMethodCalculate.markStartTimeMs("getNumberRequestParams", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        SnsMethodCalculate.markEndTimeMs("getNumberRequestParams", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        String str = c0Var.f374863a;
        boolean z16 = str == null || str.length() == 0;
        x xVar = f306855d;
        if (!z16) {
            xVar.d();
            SnsMethodCalculate.markEndTimeMs("isFinderLivingProductAd", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
            return true;
        }
        m2.e(xVar.d(), "isFinderLivingProductAd=false, no req params, snsId=" + strV, null);
        SnsMethodCalculate.markEndTimeMs("isFinderLivingProductAd", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        return false;
    }

    public static final boolean i(long j16) {
        SnsMethodCalculate.markStartTimeMs("isValidProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        boolean z16 = j16 != 0;
        SnsMethodCalculate.markEndTimeMs("isValidProductId", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        return z16;
    }

    @Override // mt3.z
    public void b() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        super.b();
        boolean z16 = pw3.l0.l0(iw1.c0.clicfg_ad_enable_update_living_product, 1) > 0;
        m2.j(d(), "clear, isEnableUpdate=" + z16, null);
        SnsMethodCalculate.markStartTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        Map map = this.f306882a;
        SnsMethodCalculate.markEndTimeMs("getModelFlows", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        ((LinkedHashMap) map).clear();
        SnsMethodCalculate.markStartTimeMs("getMutexes", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        Map map2 = this.f306883b;
        SnsMethodCalculate.markEndTimeMs("getMutexes", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        ((LinkedHashMap) map2).clear();
        if (!z16) {
            f306857f.clear();
        }
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
    }

    @Override // mt3.z
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        return f306856e;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(uu3.d3 r26, org.json.JSONArray r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt3.x.j(uu3.d3, org.json.JSONArray):void");
    }
}
