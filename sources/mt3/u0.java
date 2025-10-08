package mt3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f306833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f306834e;

    public u0(a1 a1Var, Map map) {
        this.f306834e = a1Var;
        this.f306833d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean zContainsKey;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$5");
        for (String str : this.f306833d.keySet()) {
            AdSnsInfo adSnsInfoS0 = l4.Ba().S0(r2.m(str));
            if (adSnsInfoS0 != null) {
                String strT0 = pw3.x0.t0(adSnsInfoS0.field_snsId);
                SnsInfo snsInfoConvertToSnsInfo = adSnsInfoS0.convertToSnsInfo();
                adSnsInfoS0.setExposures();
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                int iIntValue = 0;
                if (this.f306833d.containsKey(str)) {
                    iCurrentTimeMillis = ((Integer) this.f306833d.get(str)).intValue();
                    i16 = 1;
                } else {
                    i16 = 0;
                }
                if (adSnsInfoS0.field_exposureTime <= 0) {
                    adSnsInfoS0.field_exposureTime = iCurrentTimeMillis;
                    m2.j("MicroMsg.SnsAdStatistic", "update Ad ExposureTime, snsId=" + strT0 + ", exposuretime=" + iCurrentTimeMillis + "\uff0c sys.currentTimeMis=" + System.currentTimeMillis() + ", type=" + i16, null);
                }
                a1 a1Var = this.f306834e;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                boolean z16 = a1Var.f306606v;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
                if (z16) {
                    int i17 = adSnsInfoS0.field_exposureCount;
                    Map map = y0.f306881a;
                    synchronized (y0.class) {
                        SnsMethodCalculate.markStartTimeMs("hasCache", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                        if (TextUtils.isEmpty(strT0)) {
                            m2.e("AdExposureCountCache", "hasCache, err id=" + strT0, null);
                            SnsMethodCalculate.markEndTimeMs("hasCache", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                            zContainsKey = false;
                        } else {
                            zContainsKey = ((HashMap) y0.f306881a).containsKey(strT0);
                            SnsMethodCalculate.markEndTimeMs("hasCache", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                        }
                    }
                    if (zContainsKey) {
                        synchronized (y0.class) {
                            SnsMethodCalculate.markStartTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                            if (TextUtils.isEmpty(strT0)) {
                                m2.e("AdExposureCountCache", "getExposureCount, err id=" + strT0, null);
                                SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                            } else {
                                Map map2 = y0.f306881a;
                                if (((HashMap) map2).containsKey(strT0)) {
                                    iIntValue = ((Integer) ((HashMap) map2).get(strT0)).intValue();
                                    SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
                                }
                            }
                        }
                        adSnsInfoS0.field_exposureCount = iIntValue;
                    } else {
                        iIntValue = -1;
                    }
                    m2.j("AdExposureCountCache", "write db, snsId=" + strT0 + ", localId=" + str + ", cacheCount=" + iIntValue + ", exposureCountInDb=" + i17, null);
                }
                if (snsInfoConvertToSnsInfo != null) {
                    snsInfoConvertToSnsInfo.setExposures();
                }
                l4.ic().G4(snsInfoConvertToSnsInfo.field_snsId, snsInfoConvertToSnsInfo);
                l4.Ba().g1(adSnsInfoS0.field_snsId, adSnsInfoS0);
            } else {
                m2.j("AdExposureCountCache", "clear, snsInfo==null, localId=" + str, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$5");
    }
}
