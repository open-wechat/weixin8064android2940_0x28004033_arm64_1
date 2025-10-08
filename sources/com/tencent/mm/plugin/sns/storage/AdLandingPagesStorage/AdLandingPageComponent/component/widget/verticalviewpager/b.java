package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager;

import aw0.f0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j61.h0;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f156028d;

    /* renamed from: e */
    public final /* synthetic */ long f156029e;

    /* renamed from: f */
    public final /* synthetic */ long f156030f;

    /* renamed from: g */
    public final /* synthetic */ CdnLogic.VideoInfo f156031g;

    /* renamed from: h */
    public final /* synthetic */ f f156032h;

    public b(f fVar, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f156032h = fVar;
        this.f156028d = str;
        this.f156029e = j16;
        this.f156030f = j17;
        this.f156031g = videoInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$1");
        g0.INSTANCE.y(h0.CTRL_INDEX, 27);
        f0 f0VarE = g.e(this.f156032h.f156044d);
        ((MMVideoView) f0VarE).e0(this.f156028d, this.f156029e, this.f156030f, this.f156031g.svrFlag);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdLandingOnlineVideoProxy$AdLandingVideoCdnCallback$1");
    }
}
