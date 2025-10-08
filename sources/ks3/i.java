package ks3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.s3;

/* loaded from: classes4.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f293978d;

    public i(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        this.f293978d = adThumbPlayerVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$1");
        int i16 = AdThumbPlayerVideoView.I;
        SnsMethodCalculate.markStartTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293978d;
        adThumbPlayerVideoView.f153308y = null;
        SnsMethodCalculate.markEndTimeMs("access$setDelayBufferingAction$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        s3 s3VarA = AdThumbPlayerVideoView.k(adThumbPlayerVideoView).a();
        if (s3VarA != null) {
            s3VarA.k(701, 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$1");
    }
}
