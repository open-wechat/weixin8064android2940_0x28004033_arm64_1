package fr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import v52.b5;

/* loaded from: classes4.dex */
public class e extends d implements b5 {
    @Override // v52.b5
    public void a(Object obj) {
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestErrorCallBack");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestErrorCallBack");
        int i16 = -1;
        if (num == null) {
            iIntValue = -1;
        } else {
            try {
                iIntValue = num.intValue();
            } catch (Throwable unused) {
            }
        }
        if (iIntValue != 0) {
            i16 = iIntValue;
        }
        m2.j("SnsAd.FinderLivingRequest", "onCallback err, errCode=" + i16, null);
        b(i16, null);
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestErrorCallBack");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestErrorCallBack");
    }
}
