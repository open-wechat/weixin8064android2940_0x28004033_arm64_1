package gq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f255299d;

    public a0(i0 i0Var) {
        this.f255299d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 selectedTextStyleCallback = this.f255299d.getSelectedTextStyleCallback();
        if (selectedTextStyleCallback != null) {
            selectedTextStyleCallback.P0();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
