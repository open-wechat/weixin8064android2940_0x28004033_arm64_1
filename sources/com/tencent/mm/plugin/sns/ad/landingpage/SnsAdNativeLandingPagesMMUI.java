package com.tencent.mm.plugin.sns.ad.landingpage;

import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import p55.d;
import tw4.a;

@a(32)
@d(0)
/* loaded from: classes3.dex */
public class SnsAdNativeLandingPagesMMUI extends SnsAdNativeLandingPagesUI {
    @Override // com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI
    public boolean N7() {
        SnsMethodCalculate.markStartTimeMs("isMMLandingPage", "com.tencent.mm.plugin.sns.ad.landingpage.SnsAdNativeLandingPagesMMUI");
        SnsMethodCalculate.markEndTimeMs("isMMLandingPage", "com.tencent.mm.plugin.sns.ad.landingpage.SnsAdNativeLandingPagesMMUI");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI
    public String u7() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.landingpage.SnsAdNativeLandingPagesMMUI");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.landingpage.SnsAdNativeLandingPagesMMUI");
        return "MicroMsg.SnsAdNativeLandingPagesUIMM";
    }
}
