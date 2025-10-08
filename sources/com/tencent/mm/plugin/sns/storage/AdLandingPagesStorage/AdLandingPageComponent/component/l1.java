package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f155592d;

    public l1(v0 v0Var) {
        this.f155592d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$7");
        try {
            v0.O(this.f155592d);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingNewH5Comp", "there is something in wevView fix!", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$7");
    }
}
