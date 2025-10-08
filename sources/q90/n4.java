package q90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

@cv4.b
/* loaded from: classes4.dex */
public final class n4 extends bv4.w implements r90.i4 {
    public boolean aa() {
        SnsMethodCalculate.markStartTimeMs("checkErrorType", "com.tencent.mm.feature.sns.SnsCoverConfigService");
        SnsMethodCalculate.markStartTimeMs("checkErrorType", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_cover_error_code_check, true);
        SnsMethodCalculate.markEndTimeMs("checkErrorType", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        SnsMethodCalculate.markEndTimeMs("checkErrorType", "com.tencent.mm.feature.sns.SnsCoverConfigService");
        return zNa;
    }

    public boolean da(long j16) {
        SnsMethodCalculate.markStartTimeMs("needCheckFinderValid", "com.tencent.mm.feature.sns.SnsCoverConfigService");
        SnsMethodCalculate.markStartTimeMs("needCheckFinderValid", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        boolean z16 = true;
        if (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_COVER_FINDER_CHECK_INT_SYNC, -1) == 1) {
            SnsMethodCalculate.markEndTimeMs("needCheckFinderValid", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
        } else {
            if (System.currentTimeMillis() - j16 > ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_cover_finder_check_interval, 3600) * 1000) {
                SnsMethodCalculate.markEndTimeMs("needCheckFinderValid", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
            } else {
                SnsMethodCalculate.markEndTimeMs("needCheckFinderValid", "com.tencent.mm.plugin.sns.cover.config.SnsCoverConfig");
                z16 = false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("needCheckFinderValid", "com.tencent.mm.feature.sns.SnsCoverConfigService");
        return z16;
    }
}
