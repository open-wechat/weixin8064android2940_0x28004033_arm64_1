package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;
import f74.b6;
import f74.z5;
import vj.g9;
import wq4.y54;

/* loaded from: classes9.dex */
public final class f0 implements zh1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211638a;

    public f0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211638a = audioPanelTaskBarViewRecommendV2;
    }

    @Override // zh1.n
    public void onEnter() {
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211638a;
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
    }
}
