package rt3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c extends f {

    /* renamed from: e */
    public AdClickActionInfo f349553e;

    public final AdClickActionInfo c() {
        SnsMethodCalculate.markStartTimeMs("getClickInfo", "com.tencent.mm.plugin.sns.ad.preload.detector.ClickPreloadItem");
        AdClickActionInfo adClickActionInfo = this.f349553e;
        SnsMethodCalculate.markEndTimeMs("getClickInfo", "com.tencent.mm.plugin.sns.ad.preload.detector.ClickPreloadItem");
        return adClickActionInfo;
    }

    @Override // rt3.f
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.ClickPreloadItem");
        StringBuilder sb6 = new StringBuilder("ClickItem[");
        sb6.append(super.toString());
        sb6.append(", clickType=");
        AdClickActionInfo adClickActionInfo = this.f349553e;
        sb6.append(adClickActionInfo != null ? Integer.valueOf(adClickActionInfo.f152821b) : null);
        sb6.append(", scene=");
        AdClickActionInfo adClickActionInfo2 = this.f349553e;
        sb6.append(adClickActionInfo2 != null ? Integer.valueOf(adClickActionInfo2.f152819a) : null);
        sb6.append(']');
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.ClickPreloadItem");
        return string;
    }
}
