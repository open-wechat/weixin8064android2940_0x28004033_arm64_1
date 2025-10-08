package bv3;

import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class u0 {
    public static void a(SnsAdClick snsAdClick, int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsAdClickAction", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
        if (snsAdClick != null) {
            snsAdClick.f67324h = i16;
        }
        SnsMethodCalculate.markEndTimeMs("setSnsAdClickAction", "com.tencent.mm.plugin.sns.ad.utils.SnsAdClickUtil");
    }
}
