package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class pc implements Runnable {
    public pc(qc qcVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$8$1");
        ss3.k.a();
        String name = PreloadInfo.class.getName();
        xs3.d dVar = xs3.d.f427499a;
        SnsMethodCalculate.markStartTimeMs("getProcessPreload", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        di5.l lVar = xs3.d.f427501c;
        SnsMethodCalculate.markEndTimeMs("getProcessPreload", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        ss3.k.b(name, lVar);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$8$1");
    }
}
