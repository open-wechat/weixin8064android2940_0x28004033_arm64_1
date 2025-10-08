package ks3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoView;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f293967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f293968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdLandingGeneralVideoWrapper f293969f;

    public a(AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper, int i16, boolean z16) {
        this.f293969f = adLandingGeneralVideoWrapper;
        this.f293967d = i16;
        this.f293968e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper$1");
        AdLandingGeneralVideoView adLandingGeneralVideoView = this.f293969f.f153274d;
        if (adLandingGeneralVideoView != null) {
            adLandingGeneralVideoView.j0(this.f293967d, this.f293968e);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper$1");
    }
}
