package di1;

import android.view.View;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelViewNew;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FloatBallAudioPanelViewNew f211656d;

    public k1(FloatBallAudioPanelViewNew floatBallAudioPanelViewNew) {
        this.f211656d = floatBallAudioPanelViewNew;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelViewNew$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f211656d.f87631f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/audio_panel/view/FloatBallAudioPanelViewNew$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
