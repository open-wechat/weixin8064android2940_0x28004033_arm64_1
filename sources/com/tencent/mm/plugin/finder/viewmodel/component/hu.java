package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hu implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ iu f126590d;

    public hu(iu iuVar) {
        this.f126590d = iuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bo2.q qVar = this.f126590d.f25580a;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, null, false, null, 14, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
