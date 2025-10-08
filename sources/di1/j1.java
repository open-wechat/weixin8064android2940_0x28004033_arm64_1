package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FloatBallAudioPanelView f211653d;

    public j1(FloatBallAudioPanelView floatBallAudioPanelView) {
        this.f211653d = floatBallAudioPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f211653d.f87627g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
