package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f155552d;

    public j4(n4 n4Var) {
        this.f155552d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        n4 n4Var = this.f155552d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$3");
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 19);
            double d16 = (u4.T(n4Var.f155639e.f155749r).f315121x1 / 1024.0f) / 1024.0f;
            if (com.tencent.mm.sdk.platformtools.x8.K0(u4.T(n4Var.f155639e.f155749r).f315123z1)) {
                string = n4Var.f155639e.f155749r.f155306d.getString(R.string.j5z);
            } else if (d16 > 0.0d) {
                String str = String.format("%.1f", Double.valueOf(d16));
                u4 u4Var = n4Var.f155639e.f155749r;
                string = u4Var.f155306d.getString(R.string.j61, u4.T(u4Var).f315123z1, str);
            } else {
                u4 u4Var2 = n4Var.f155639e.f155749r;
                string = u4Var2.f155306d.getString(R.string.j60, u4.T(u4Var2).f315123z1);
            }
            String str2 = string;
            pw3.b0.e(u4.Z(n4Var.f155639e.f155749r), u4.a0(n4Var.f155639e.f155749r), 0, 13, u4.b0(n4Var.f155639e.f155749r), u4.c0(n4Var.f155639e.f155749r), 1);
            nr3.z.m(new pw3.c(u4.b0(n4Var.f155639e.f155749r), u4.d0(n4Var.f155639e.f155749r), u4.e0(n4Var.f155639e.f155749r), u4.c0(n4Var.f155639e.f155749r), u4.f0(n4Var.f155639e.f155749r), u4.g0(n4Var.f155639e.f155749r), u4.h0(n4Var.f155639e.f155749r), 1, 101));
            tw4.e1.z(n4Var.f155639e.f155749r.f155306d, str2, "", "\u662f", "\u5426", new i4(this), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LogStateTransitionState", "showAutoDownloadDialog exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$3");
    }
}
