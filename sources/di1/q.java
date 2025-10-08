package di1;

import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;
import gf5.q20;

/* loaded from: classes9.dex */
public final class q implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211673d;

    public q(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        this.f211673d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211673d;
        AudioPanelTaskBarViewRecommendMusicList.q(audioPanelTaskBarViewRecommendMusicList, (q20) obj);
        audioPanelTaskBarViewRecommendMusicList.v();
    }
}
