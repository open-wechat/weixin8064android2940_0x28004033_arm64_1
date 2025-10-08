package q84;

import android.view.View;
import com.tencent.mm.plugin.ting.playapp.radio_channel.floatball.TingRadioChannelFloatBallView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TingRadioChannelFloatBallView f333697d;

    public f(TingRadioChannelFloatBallView tingRadioChannelFloatBallView) {
        this.f333697d = tingRadioChannelFloatBallView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/radio_channel/floatball/TingRadioChannelFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f333697d.f164764e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/radio_channel/floatball/TingRadioChannelFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
