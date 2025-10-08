package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f211690e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList, String str) {
        super(0);
        this.f211689d = audioPanelTaskBarViewRecommendMusicList;
        this.f211690e = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = AudioPanelTaskBarViewRecommendMusicList.f87580z;
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211689d;
        boolean z16 = !audioPanelTaskBarViewRecommendMusicList.t();
        AudioPanelTaskBarViewRecommendMusicList.r(audioPanelTaskBarViewRecommendMusicList, this.f211690e, z16);
        AudioPanelTaskBarViewRecommendMusicList.s(audioPanelTaskBarViewRecommendMusicList, audioPanelTaskBarViewRecommendMusicList.getSubTitle(), z16);
        return oh5.f0.f319900a;
    }
}
