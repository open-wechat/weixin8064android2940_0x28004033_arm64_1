package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f155611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155612e;

    public m3(s4 s4Var, int i16) {
        this.f155612e = s4Var;
        this.f155611d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f155611d;
        s4 s4Var = this.f155612e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$1");
        try {
            String strT = s4.t(s4Var, i16, (u4.T(s4Var.f155749r).f315121x1 / 1024.0f) / 1024.0f);
            s4.u(s4Var, i16, 0);
            nr3.z.m(new pw3.c(u4.b0(s4Var.f155749r), u4.d0(s4Var.f155749r), u4.e0(s4Var.f155749r), u4.c0(s4Var.f155749r), u4.f0(s4Var.f155749r), u4.g0(s4Var.f155749r), u4.h0(s4Var.f155749r), u4.X(s4Var.f155749r), 103));
            tw4.e1.t(s4Var.f155749r.f155306d, strT, "", new k3(this), new l3(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp.GroceryDownload", "showGroceryDownload exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$1");
    }
}
