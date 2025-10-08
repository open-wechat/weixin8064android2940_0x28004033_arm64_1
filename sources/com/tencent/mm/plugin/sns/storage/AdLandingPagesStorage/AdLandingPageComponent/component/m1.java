package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f155608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f155609e;

    public m1(v0 v0Var, int i16) {
        this.f155609e = v0Var;
        this.f155608d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$8");
        v0 v0Var = this.f155609e;
        View view = v0Var.f155313n;
        if (view != null && (i16 = this.f155608d) >= 0) {
            try {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int iO = (int) mx3.z0.o(i16, 1, 750, 1);
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "adJuestHeight, curH=" + layoutParams.height + ", newH=" + i16 + ", newPx=" + iO, null);
                if (layoutParams.height != iO) {
                    ((nx3.v0) v0Var.w()).f315131n = iO;
                    v0Var.f();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "adJuestHeight exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$8");
    }
}
