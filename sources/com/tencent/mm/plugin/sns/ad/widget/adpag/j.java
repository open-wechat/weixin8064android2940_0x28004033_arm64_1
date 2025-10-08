package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f153575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f153576e;

    public j(y yVar, MMPAGView mMPAGView) {
        this.f153575d = yVar;
        this.f153576e = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$doPAGStartPlay$1$1$1");
        String strJ = this.f153575d.j();
        try {
            this.f153576e.g();
        } catch (Throwable th6) {
            pw3.p.c(strJ, th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$doPAGStartPlay$1$1$1");
    }
}
