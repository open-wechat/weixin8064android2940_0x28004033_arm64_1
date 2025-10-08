package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.f0;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdAlphaPlayerView f294287d;

    public c(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294287d = adAlphaPlayerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$11");
        AdAlphaPlayerView adAlphaPlayerView = this.f294287d;
        if (AdAlphaPlayerView.a(adAlphaPlayerView) != null) {
            ((f0) AdAlphaPlayerView.a(adAlphaPlayerView)).a(adAlphaPlayerView, "player start error");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$11");
    }
}
