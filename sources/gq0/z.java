package gq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f255353d;

    public z(i0 i0Var) {
        this.f255353d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f255353d;
        i0.a(i0Var, i0Var.f255327p);
        i0Var.f255319e.setVisibility(8);
        i0Var.f255320f.setVisibility(8);
        i0Var.f255321g.setVisibility(0);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
