package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f155581d;

    public k4(m4 m4Var) {
        this.f155581d = m4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$4$1");
        m4 m4Var = this.f155581d;
        u4.S(m4Var.f155613d.f155639e.f155749r).k(12);
        nr3.z.l(new pw3.c(u4.b0(m4Var.f155613d.f155639e.f155749r), u4.d0(m4Var.f155613d.f155639e.f155749r), u4.e0(m4Var.f155613d.f155639e.f155749r), u4.c0(m4Var.f155613d.f155639e.f155749r), u4.f0(m4Var.f155613d.f155639e.f155749r), u4.g0(m4Var.f155613d.f155639e.f155749r), u4.h0(m4Var.f155613d.f155639e.f155749r), u4.X(m4Var.f155613d.f155639e.f155749r), 102));
        pw3.b0.e(u4.Z(m4Var.f155613d.f155639e.f155749r), u4.a0(m4Var.f155613d.f155639e.f155749r), 1, 14, u4.b0(m4Var.f155613d.f155639e.f155749r), u4.c0(m4Var.f155613d.f155639e.f155749r), 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 22);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$4$1");
    }
}
