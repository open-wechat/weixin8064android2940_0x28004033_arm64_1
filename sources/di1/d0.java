package di1;

import com.tencent.mm.app.k2;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;

/* loaded from: classes9.dex */
public final class d0 extends k2 {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211631d;

    public d0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211631d = audioPanelTaskBarViewRecommendV2;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        this.f211631d.f87597v = true;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211631d;
        if (audioPanelTaskBarViewRecommendV2.f87597v) {
            audioPanelTaskBarViewRecommendV2.f87597v = false;
            audioPanelTaskBarViewRecommendV2.p(c0.f211626e);
        }
    }
}
