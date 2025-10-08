package rq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a6 f348510d;

    public y5(a6 a6Var) {
        this.f348510d = a6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicRecommendedUseUIC$musicTipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a6 a6Var = this.f348510d;
        js0.m7 m7Var = (js0.m7) a6Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.b5(m7Var, null), 3, null);
        a6Var.F3().V3(kq0.b.f293544e);
        a6Var.O3();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/MusicRecommendedUseUIC$musicTipView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
