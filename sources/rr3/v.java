package rr3;

import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f348846d;

    public v(SnsInfo snsInfo) {
        this.f348846d = snsInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion$checkPreload$1");
        try {
            SnsMethodCalculate.markStartTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
            boolean z17 = true;
            SnsInfo snsInfo = this.f348846d;
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
                z16 = false;
            } else {
                ADXml adXml = snsInfo.getAdXml();
                z16 = (adXml != null ? adXml.randomPickCardAdInfo : null) != null;
                SnsMethodCalculate.markEndTimeMs("isRandomPickCardAd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
            }
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("isExpEnablePreload", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_preload_egg_canvas_process, 1) <= 0) {
                    z17 = false;
                }
                SnsMethodCalculate.markEndTimeMs("isExpEnablePreload", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion");
                if (z17) {
                    m2.j("RandomPickCardLogic", "startToolsProcess", null);
                    pw3.l0.r0();
                }
            }
        } catch (Throwable th6) {
            pw3.p.c("RandomPickCardLogic", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic$Companion$checkPreload$1");
    }
}
