package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f4 f155426d;

    public e4(f4 f4Var) {
        this.f155426d = f4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState$1");
        f4 f4Var = this.f155426d;
        u4.U(f4Var.f155447e.f155749r).setVisibility(8);
        if (!u4.W(f4Var.f155447e.f155749r)) {
            u4.V(f4Var.f155447e.f155749r).setVisibility(0);
        }
        u4.V(f4Var.f155447e.f155749r).setText(R.string.j74);
        f4Var.f155447e.f155749r.q0(false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState$1");
    }
}
