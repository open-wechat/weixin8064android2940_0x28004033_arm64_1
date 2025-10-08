package oc1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f317824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317825e;

    public w(x xVar, int i16) {
        this.f317824d = xVar;
        this.f317825e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/collection/CollectionDragSortAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f317824d;
        DragSortListView dragSortListView = xVar.f317827e;
        if (dragSortListView != null) {
            dragSortListView.f199109y1 = false;
            dragSortListView.u(this.f317825e, 0.0f);
        }
        Context context = xVar.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        le1.j jVar = new le1.j(context, true);
        jVar.a((String) xVar.f317829g.getValue());
        jVar.b(1500L);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/collection/CollectionDragSortAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
