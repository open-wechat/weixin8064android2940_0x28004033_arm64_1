package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class od implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ pd f160134d;

    public od(pd pdVar) {
        this.f160134d = pdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2$1");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "onFinish, vabriate", null);
        pw3.x0.H0(new long[]{0, 60});
        pd pdVar = this.f160134d;
        if (sd.b(pdVar.f160191a) != null) {
            sd.b(pdVar.f160191a).setBackground(null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$2$1");
    }
}
