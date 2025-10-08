package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f155613d;

    public m4(n4 n4Var) {
        this.f155613d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$4");
        n4 n4Var = this.f155613d;
        if (u4.i0(n4Var.f155639e.f155749r)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 21);
            com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "download not in wifi!", null);
            pw3.b0.e(u4.Z(n4Var.f155639e.f155749r), u4.a0(n4Var.f155639e.f155749r), 0, 14, u4.b0(n4Var.f155639e.f155749r), u4.c0(n4Var.f155639e.f155749r), 1);
            nr3.z.m(new pw3.c(u4.b0(n4Var.f155639e.f155749r), u4.d0(n4Var.f155639e.f155749r), u4.e0(n4Var.f155639e.f155749r), u4.c0(n4Var.f155639e.f155749r), u4.f0(n4Var.f155639e.f155749r), u4.g0(n4Var.f155639e.f155749r), u4.h0(n4Var.f155639e.f155749r), u4.X(n4Var.f155639e.f155749r), 102));
            tw4.e1.n(n4Var.f155639e.f155749r.f155306d, R.string.l5x, R.string.l5y, new k4(this), new l4(this));
        } else {
            int i16 = u4.T(n4Var.f155639e.f155749r).Q1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp.GroceryDownload", "showDownloadTip = " + i16, null);
            if (i16 != 1) {
                u4.S(n4Var.f155639e.f155749r).k(12);
            } else if (AdLandingPagesProxy.getInstance().isPaused(u4.T(n4Var.f155639e.f155749r).f315118u1)) {
                s4.s(n4Var.f155639e, 1);
            } else {
                s4.s(n4Var.f155639e, 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$4");
    }
}
