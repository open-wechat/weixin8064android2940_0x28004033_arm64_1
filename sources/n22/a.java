package n22;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f308253d;

    public a(b bVar) {
        this.f308253d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bo2.q qVar = this.f308253d.f25580a;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, bo2.r.f17217e, false, null, 13, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
