package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import rd5.t0;

/* loaded from: classes4.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f153596d;

    /* renamed from: e */
    public final /* synthetic */ MMPAGView f153597e;

    public x(y yVar, MMPAGView mMPAGView) {
        this.f153596d = yVar;
        this.f153597e = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$resetAndRemovePAGView$1$1$1");
        String strJ = this.f153596d.j();
        MMPAGView mMPAGView = this.f153597e;
        y yVar = this.f153596d;
        try {
            mMPAGView.n();
            ((t0) t0.f344539d).g(new w(yVar, mMPAGView));
        } catch (Throwable th6) {
            pw3.p.c(strJ, th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$resetAndRemovePAGView$1$1$1");
    }
}
