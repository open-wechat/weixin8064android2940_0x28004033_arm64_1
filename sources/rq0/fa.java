package rq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class fa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ la f347943d;

    public fa(la laVar) {
        this.f347943d = laVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC$subtitleTipView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        la laVar = this.f347943d;
        js0.m7 m7Var = (js0.m7) laVar.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.w2(m7Var, null), 3, null);
        la.Q3(laVar);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/SubtitleRecommendedUseUIC$subtitleTipView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
