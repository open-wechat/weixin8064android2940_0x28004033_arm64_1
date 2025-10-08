package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarBaseView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AudioPanelTaskBarBaseView f211630d;

    public d(AudioPanelTaskBarBaseView audioPanelTaskBarBaseView) {
        this.f211630d = audioPanelTaskBarBaseView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView$initRecentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AudioPanelTaskBarBaseView.l(this.f211630d, false, false, 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/AudioPanelTaskBarBaseView$initRecentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
