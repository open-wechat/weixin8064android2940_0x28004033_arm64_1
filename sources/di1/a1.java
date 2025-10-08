package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewV5;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewV5 f211621d;

    public a1(AudioPanelTaskBarViewV5 audioPanelTaskBarViewV5) {
        this.f211621d = audioPanelTaskBarViewV5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initRecentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AudioPanelTaskBarBaseView.l(this.f211621d, false, false, 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarViewV5$initRecentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
