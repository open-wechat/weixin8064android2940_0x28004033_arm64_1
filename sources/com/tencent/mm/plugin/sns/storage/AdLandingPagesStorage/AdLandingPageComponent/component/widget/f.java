package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f155911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f155912e;

    public f(u uVar, double d16) {
        this.f155912e = uVar;
        this.f155911d = d16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$3");
        double d16 = this.f155911d;
        Double dValueOf = Double.valueOf(d16);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SightPlayController", "SeekToFrame   %f  %s", dValueOf, c4.b(true));
        u.g(this.f155912e, d16);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$3");
    }
}
