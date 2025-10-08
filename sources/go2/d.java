package go2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f254808d;

    public d(e eVar, f fVar, int i16) {
        this.f254808d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f254808d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/indictor/FinderMediaGestureIndicator$SliderAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
