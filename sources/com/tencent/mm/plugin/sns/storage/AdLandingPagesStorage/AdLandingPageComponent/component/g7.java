package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x7 f155480d;

    public g7(x7 x7Var) {
        this.f155480d = x7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7 x7Var = this.f155480d;
        x7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("invisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            if (x7Var.C) {
                if (x7Var.Z.getVisibility() == 0) {
                    x7Var.Z.setVisibility(4);
                    ImageView imageView = x7Var.f156083p0;
                    if (imageView != null) {
                        imageView.setVisibility(4);
                    }
                    da daVar = x7Var.f156087s1;
                    if (daVar != null) {
                        daVar.a(false);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("invisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$1");
    }
}
