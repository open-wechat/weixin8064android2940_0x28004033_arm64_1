package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class q5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f272977d;

    public q5(c6 c6Var) {
        this.f272977d = c6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$resumePAGPlay$1");
        StringBuilder sb6 = new StringBuilder();
        c6 c6Var = this.f272977d;
        sb6.append(c6Var.j());
        sb6.append("_pagViewPlay");
        String string = sb6.toString();
        try {
            MMPAGView mMPAGViewC = c6.C(c6Var);
            if (mMPAGViewC != null) {
                mMPAGViewC.g();
            }
        } catch (Throwable th6) {
            pw3.p.c(string, th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$resumePAGPlay$1");
    }
}
