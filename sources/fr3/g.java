package fr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import v52.b5;

/* loaded from: classes4.dex */
public class g extends d implements b5 {
    @Override // v52.b5
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBackWithoutParam");
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBackWithoutParam");
        try {
            m2.j("SnsAd.FinderLivingRequest", "onCallback succ", null);
            b(0, null);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBackWithoutParam");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBackWithoutParam");
    }
}
