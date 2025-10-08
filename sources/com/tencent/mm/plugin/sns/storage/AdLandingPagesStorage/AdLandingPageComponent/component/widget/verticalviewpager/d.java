package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f156037d;

    /* renamed from: e */
    public final /* synthetic */ long f156038e;

    /* renamed from: f */
    public final /* synthetic */ long f156039f;

    /* renamed from: g */
    public final /* synthetic */ f f156040g;

    public d(f fVar, String str, long j16, long j17) {
        this.f156040g = fVar;
        this.f156037d = str;
        this.f156038e = j16;
        this.f156039f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$3");
        g.e(this.f156040g.f156044d).f(this.f156037d, this.f156038e, this.f156039f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$3");
    }
}
