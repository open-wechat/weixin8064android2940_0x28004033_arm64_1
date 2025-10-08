package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g6 f155449d;

    public f6(g6 g6Var) {
        this.f155449d = g6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$2");
        g6 g6Var = this.f155449d;
        int measuredWidth = g6Var.f155476w.getMeasuredWidth();
        int i16 = g6Var.f155315p;
        if (measuredWidth > i16) {
            int i17 = (measuredWidth - i16) / 2;
            g6Var.f155477x = i17;
            g6Var.f155478y.scrollBy(i17, 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$2");
    }
}
