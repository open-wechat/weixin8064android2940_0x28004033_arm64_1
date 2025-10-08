package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m3 f155580d;

    public k3(m3 m3Var) {
        this.f155580d = m3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$1$1");
        m3 m3Var = this.f155580d;
        m3Var.f155612e.k(12);
        s4.u(m3Var.f155612e, m3Var.f155611d, 1);
        nr3.z.l(new pw3.c(u4.b0(m3Var.f155612e.f155749r), u4.d0(m3Var.f155612e.f155749r), u4.e0(m3Var.f155612e.f155749r), u4.c0(m3Var.f155612e.f155749r), u4.f0(m3Var.f155612e.f155749r), u4.g0(m3Var.f155612e.f155749r), u4.h0(m3Var.f155612e.f155749r), u4.X(m3Var.f155612e.f155749r), 103));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$1$1");
    }
}
