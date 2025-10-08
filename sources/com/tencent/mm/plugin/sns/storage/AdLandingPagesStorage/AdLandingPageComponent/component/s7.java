package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f155759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x7 f155760e;

    public s7(x7 x7Var, int i16) {
        this.f155760e = x7Var;
        this.f155759d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$9");
        x7 x7Var = this.f155760e;
        if (x7.Z(x7Var) != null) {
            x7.Z(x7Var).a(this.f155759d);
            x7.b0(x7Var, x7Var.S());
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$9");
    }
}
