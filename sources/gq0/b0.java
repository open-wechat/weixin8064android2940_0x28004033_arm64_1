package gq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f255301d;

    public b0(i0 i0Var) {
        this.f255301d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 selectedTextStyleCallback = this.f255301d.getSelectedTextStyleCallback();
        if (selectedTextStyleCallback != null) {
            selectedTextStyleCallback.S2();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
