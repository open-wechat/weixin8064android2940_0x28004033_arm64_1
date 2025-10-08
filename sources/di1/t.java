package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;
import java.util.ArrayList;
import pa0.e4;
import vj.j9;

/* loaded from: classes9.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211679d;

    public t(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        this.f211679d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendMusicList$initRecentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AudioPanelTaskBarViewRecommendMusicList.f87580z;
        AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList = this.f211679d;
        if (audioPanelTaskBarViewRecommendMusicList.t()) {
            AudioPanelTaskBarBaseView.l(audioPanelTaskBarViewRecommendMusicList, false, true, 1, null);
            ((e4) ((j9) bv4.n0.c(j9.class))).f325950d = Boolean.TRUE;
            y84.a.f432916a.g("key_clicked_recommend", true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewRecommendMusicList$initRecentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
