package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z3 f156124d;

    public y3(z3 z3Var) {
        this.f156124d = z3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback$1");
        z3 z3Var = this.f156124d;
        if (u4.j0(z3Var.f156142a.f155749r) != null && u4.j0(z3Var.f156142a.f155749r).isShowing()) {
            u4.j0(z3Var.f156142a.f155749r).dismiss();
            Context context = z3Var.f156142a.f155749r.f155306d;
            if (context != null) {
                tw4.u7.h(context, context.getString(R.string.j6t));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback$1");
    }
}
