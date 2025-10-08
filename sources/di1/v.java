package di1;

import android.widget.TextView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendMusicList;

/* loaded from: classes9.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendMusicList f211684d;

    public v(AudioPanelTaskBarViewRecommendMusicList audioPanelTaskBarViewRecommendMusicList) {
        this.f211684d = audioPanelTaskBarViewRecommendMusicList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f211684d.f87584s;
        if (textView != null) {
            textView.setSelected(true);
        } else {
            kotlin.jvm.internal.o.o("recommendDesc");
            throw null;
        }
    }
}
