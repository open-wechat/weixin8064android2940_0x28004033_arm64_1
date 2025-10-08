package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class v5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f273063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f273064e;

    public v5(c6 c6Var, MMPAGView mMPAGView) {
        this.f273063d = c6Var;
        this.f273064e = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$1$1$1");
        String str = this.f273063d.j() + "reset_pagViewRelease";
        try {
            this.f273064e.h();
        } catch (Throwable th6) {
            pw3.p.c(str, th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$1$1$1");
    }
}
