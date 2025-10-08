package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f156116d;

    public y0(v0 v0Var) {
        this.f156116d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$12");
        v0 v0Var = this.f156116d;
        if (v0.T(v0Var) == null) {
            Context context = v0Var.f155306d;
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                com.tencent.mm.ui.widget.dialog.r3 r3VarH = ps3.a.h(v0Var.f155306d, R.string.j7v, null);
                SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                v0Var.B = r3VarH;
                SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            }
        }
        if (v0.T(v0Var) != null && !v0.T(v0Var).isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "showLoading", null);
            v0.T(v0Var).show();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$12");
    }
}
