package di1;

import android.widget.TextView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211637d;

    public f(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        this.f211637d = audioPanelTaskBarBaseView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView recentDescTextView = this.f211637d.getRecentDescTextView();
        if (recentDescTextView == null) {
            return;
        }
        recentDescTextView.setSelected(true);
    }
}
