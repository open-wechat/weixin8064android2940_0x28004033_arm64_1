package rv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f350213d;

    public u1(MMPAGView mMPAGView) {
        this.f350213d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$doReset$1");
        MMPAGView mMPAGView = this.f350213d;
        try {
            mMPAGView.n();
            ((rd5.t0) rd5.t0.f344539d).g(new t1(mMPAGView));
        } catch (Throwable th6) {
            pw3.p.c("SnsAdInteractionTagViewreset_pagViewStop", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$doReset$1");
    }
}
