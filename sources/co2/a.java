package co2;

import android.content.res.Resources;
import android.view.View;
import bo2.q;
import bo2.r;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f25563d;

    public a(b bVar) {
        this.f25563d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f25563d.f25580a;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, r.f17217e, false, null, 13, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
