package n84;

import android.view.View;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TingCustomFlotBallView f309411d;

    public i(TingCustomFlotBallView tingCustomFlotBallView) {
        this.f309411d = tingCustomFlotBallView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/playapp/custom/TingCustomFlotBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f309411d.f164752e;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ting/playapp/custom/TingCustomFlotBallView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
