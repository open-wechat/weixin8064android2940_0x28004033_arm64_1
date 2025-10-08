package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f156033d;

    /* renamed from: e */
    public final /* synthetic */ long f156034e;

    /* renamed from: f */
    public final /* synthetic */ long f156035f;

    /* renamed from: g */
    public final /* synthetic */ f f156036g;

    public c(f fVar, String str, long j16, long j17) {
        this.f156036g = fVar;
        this.f156033d = str;
        this.f156034e = j16;
        this.f156035f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$2");
        g0.INSTANCE.y(h0.CTRL_INDEX, 29);
        g.e(this.f156036g.f156044d).onDataAvailable(this.f156033d, this.f156034e, this.f156035f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$2");
    }
}
