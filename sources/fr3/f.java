package fr3;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import v52.b5;

/* loaded from: classes4.dex */
public class f extends d implements b5 {
    @Override // v52.b5
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
        Boolean bool = (Boolean) obj;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
        if (bool == null) {
            try {
                m2.s("SnsAd.FinderLivingRequest", "the RequestSuccessCallBack value is null", null);
            } catch (Throwable unused) {
            }
        }
        c(0, bool == null ? false : bool.booleanValue());
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
    }

    public final void c(int i16, boolean z16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("onSuccessCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
        int i18 = this.f232973b;
        if (i18 == 1) {
            SnsMethodCalculate.markStartTimeMs("getNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("getNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
                i17 = 513;
            } else {
                SnsMethodCalculate.markEndTimeMs("getNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
                i17 = CdnLogic.kAppTypeFestivalImage;
            }
        } else if (i18 == 3) {
            SnsMethodCalculate.markStartTimeMs("getLiveState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("getLiveState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
                i17 = 770;
            } else {
                SnsMethodCalculate.markEndTimeMs("getLiveState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
                i17 = 771;
            }
        } else {
            i17 = 0;
        }
        b(i16, Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("onSuccessCallback", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest$RequestSuccessCallBack");
    }
}
