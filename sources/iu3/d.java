package iu3;

import com.tencent.mm.plugin.sns.ad.widget.living.i0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class d implements fr3.b {
    public d(g gVar) {
    }

    @Override // fr3.b
    public void a(String str, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$4");
        try {
            m2.j("SnsAd.DynamicUpdate", "the requestLivingNoticeState return errorCode is  " + i17, null);
            if (i17 == 0 && (obj instanceof Integer)) {
                m2.j("SnsAd.DynamicUpdate", "requestLivingNoticeState, the snsId is " + str + ", livingStatus is " + obj, null);
                i0.g(str, ((Integer) obj).intValue());
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$4");
    }
}
