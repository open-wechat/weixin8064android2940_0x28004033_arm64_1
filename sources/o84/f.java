package o84;

import android.view.View;
import com.tencent.mm.plugin.ting.playapp.finderaudio.FinderAudioFloatBallView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioFloatBallView f317329d;

    public f(FinderAudioFloatBallView finderAudioFloatBallView) {
        this.f317329d = finderAudioFloatBallView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/finderaudio/FinderAudioFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f317329d.f164758e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/finderaudio/FinderAudioFloatBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
