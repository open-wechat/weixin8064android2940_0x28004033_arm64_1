package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        super(0);
        this.f211693d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // di5.a
    public Object invoke() {
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211693d;
        audioPanelTaskBarViewRecommendMusicList.n(audioPanelTaskBarViewRecommendMusicList.getMCurrentPlayState());
        return oh5.f0.f319900a;
    }
}
