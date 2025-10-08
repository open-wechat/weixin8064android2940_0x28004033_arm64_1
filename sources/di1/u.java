package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        super(0);
        this.f211681d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // di5.a
    public Object invoke() {
        zh1.p onEnterPlayerCallback = this.f211681d.getOnEnterPlayerCallback();
        if (onEnterPlayerCallback != null) {
            ((f44.a) onEnterPlayerCallback).a();
        }
        return oh5.f0.f319900a;
    }
}
