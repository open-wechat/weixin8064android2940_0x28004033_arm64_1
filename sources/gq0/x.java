package gq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f255351d;

    public x(i0 i0Var) {
        this.f255351d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f255351d;
        i0.a(i0Var, i0Var.f255325n);
        i0Var.f255319e.setVisibility(0);
        i0Var.f255320f.setVisibility(8);
        i0Var.f255321g.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
