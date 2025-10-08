package uo0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f374573d;

    public g(f0 f0Var) {
        this.f374573d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/duration/DurationModifyPanelUIC$initQuickAdjust$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f374573d;
        kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new v(f0Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/duration/DurationModifyPanelUIC$initQuickAdjust$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
