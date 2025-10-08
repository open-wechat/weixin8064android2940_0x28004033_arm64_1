package rv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f350209d;

    public t1(MMPAGView mMPAGView) {
        this.f350209d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$doReset$1$1$1");
        try {
            this.f350209d.h();
        } catch (Throwable th6) {
            pw3.p.c("SnsAdInteractionTagViewreset_pagViewRelease", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$doReset$1$1$1");
    }
}
