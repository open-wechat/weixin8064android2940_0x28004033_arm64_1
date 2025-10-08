package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f155520d;

    public i4(j4 j4Var) {
        this.f155520d = j4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$3$1");
        j4 j4Var = this.f155520d;
        u4.Y(j4Var.f155552d.f155639e.f155749r, 1);
        u4.S(j4Var.f155552d.f155639e.f155749r).k(0);
        pw3.b0.e(u4.Z(j4Var.f155552d.f155639e.f155749r), u4.a0(j4Var.f155552d.f155639e.f155749r), 1, 13, u4.b0(j4Var.f155552d.f155639e.f155749r), u4.c0(j4Var.f155552d.f155639e.f155749r), 1);
        nr3.z.l(new pw3.c(u4.b0(j4Var.f155552d.f155639e.f155749r), u4.d0(j4Var.f155552d.f155639e.f155749r), u4.e0(j4Var.f155552d.f155639e.f155749r), u4.c0(j4Var.f155552d.f155639e.f155749r), u4.f0(j4Var.f155552d.f155639e.f155749r), u4.g0(j4Var.f155552d.f155639e.f155749r), u4.h0(j4Var.f155552d.f155639e.f155749r), u4.X(j4Var.f155552d.f155639e.f155749r), 101));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 20);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$3$1");
    }
}
