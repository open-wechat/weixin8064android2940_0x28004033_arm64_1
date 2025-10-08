package np0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f313217d;

    public t2(u2 u2Var) {
        this.f313217d = u2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationVolumePanel$initListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u2 u2Var = this.f313217d;
        di5.l onAutoAdjustStateChange = u2Var.getOnAutoAdjustStateChange();
        boolean z16 = false;
        if (onAutoAdjustStateChange != null && ((Boolean) onAutoAdjustStateChange.invoke(null)).booleanValue()) {
            z16 = true;
        }
        u2Var.M(z16);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationVolumePanel$initListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
