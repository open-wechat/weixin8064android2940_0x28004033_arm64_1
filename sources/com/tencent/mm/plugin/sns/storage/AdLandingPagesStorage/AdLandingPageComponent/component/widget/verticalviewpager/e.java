package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f156041d;

    /* renamed from: e */
    public final /* synthetic */ int f156042e;

    /* renamed from: f */
    public final /* synthetic */ f f156043f;

    public e(f fVar, String str, int i16) {
        this.f156043f = fVar;
        this.f156041d = str;
        this.f156042e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$4");
        g0.INSTANCE.y(h0.CTRL_INDEX, 31);
        g.e(this.f156043f.f156044d).n(this.f156041d, this.f156042e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$4");
    }
}
