package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f155341d;

    public b4(d4 d4Var) {
        this.f155341d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState$2");
        d4 d4Var = this.f155341d;
        d4Var.f155411e.k(12);
        pw3.b0.e(u4.Z(d4Var.f155411e.f155749r), u4.a0(d4Var.f155411e.f155749r), 1, 14, u4.b0(d4Var.f155411e.f155749r), u4.c0(d4Var.f155411e.f155749r), 1);
        nr3.z.l(new pw3.c(u4.b0(d4Var.f155411e.f155749r), u4.d0(d4Var.f155411e.f155749r), u4.e0(d4Var.f155411e.f155749r), u4.c0(d4Var.f155411e.f155749r), u4.f0(d4Var.f155411e.f155749r), u4.g0(d4Var.f155411e.f155749r), u4.h0(d4Var.f155411e.f155749r), u4.X(d4Var.f155411e.f155749r), 102));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState$2");
    }
}
