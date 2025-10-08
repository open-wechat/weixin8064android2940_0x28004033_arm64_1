package mt3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f306881a = new HashMap();

    public static synchronized int a(AdSnsInfo adSnsInfo) {
        int iIntValue;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
        int i16 = 0;
        if (adSnsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
            return 0;
        }
        String strT0 = pw3.x0.t0(adSnsInfo.field_snsId);
        Map map = f306881a;
        if (((HashMap) map).containsKey(strT0)) {
            iIntValue = ((Integer) ((HashMap) map).get(strT0)).intValue();
            z16 = true;
        } else {
            iIntValue = adSnsInfo.field_exposureCount;
            z16 = false;
        }
        if (iIntValue >= 0) {
            i16 = iIntValue;
        }
        m2.j("AdExposureCountCache", "getExposureCount, id=" + strT0 + ", count=" + i16 + ", useCache=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
        return i16;
    }

    public static synchronized void b(String str) {
        SnsMethodCalculate.markStartTimeMs("removeExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("removeExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
            return;
        }
        ((HashMap) f306881a).remove(str);
        m2.j("AdExposureCountCache", "removeExposureCount, id=" + str, null);
        SnsMethodCalculate.markEndTimeMs("removeExposureCount", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$AdExposureCountCache");
    }
}
