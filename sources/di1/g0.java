package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import f74.b6;
import f74.z5;
import vj.g9;
import wq4.y54;

/* loaded from: classes9.dex */
public final class g0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211641d;

    public g0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211641d = audioPanelTaskBarViewRecommendV2;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211641d;
        zh1.p onEnterPlayerCallback = audioPanelTaskBarViewRecommendV2.getOnEnterPlayerCallback();
        if (onEnterPlayerCallback != null) {
            ((f44.a) onEnterPlayerCallback).a();
        }
        g9 g9Var = (g9) bv4.n0.c(g9.class);
        y54 y54Var = audioPanelTaskBarViewRecommendV2.f87599x;
        String str = audioPanelTaskBarViewRecommendV2.f87600y;
        b6 b6Var = (b6) g9Var;
        if (b6Var.da()) {
            b6Var.Ca(new z5(b6Var, y54Var, str));
        }
        return oh5.f0.f319900a;
    }
}
