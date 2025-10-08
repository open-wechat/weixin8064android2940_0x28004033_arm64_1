package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class a0 {
    public static final boolean a() {
        SnsMethodCalculate.markStartTimeMs("isAdLoadBigImage", "com.tencent.mm.plugin.sns.ad.helper.AdExpConfig");
        int iL0 = pw3.l0.l0(iw1.c0.clicfg_ad_load_big_image, 0);
        boolean z16 = iL0 > 0;
        com.tencent.mm.sdk.platformtools.m2.j("AdExpConfig", "isAdLoadBigImage, value=" + iL0 + ", ret=" + z16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1560, z16 ? 15 : 16);
        SnsMethodCalculate.markEndTimeMs("isAdLoadBigImage", "com.tencent.mm.plugin.sns.ad.helper.AdExpConfig");
        return z16;
    }

    public static final boolean b() {
        SnsMethodCalculate.markStartTimeMs("isDisableNinePicLoadBigImage", "com.tencent.mm.plugin.sns.ad.helper.AdExpConfig");
        int iL0 = pw3.l0.l0(iw1.c0.clicfg_disable_nine_pic_load_big_image, 0);
        boolean z16 = iL0 > 0;
        com.tencent.mm.sdk.platformtools.m2.j("AdExpConfig", "isDisableNinePicLoadBigImage, value=" + iL0 + ", ret=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isDisableNinePicLoadBigImage", "com.tencent.mm.plugin.sns.ad.helper.AdExpConfig");
        return z16;
    }
}
