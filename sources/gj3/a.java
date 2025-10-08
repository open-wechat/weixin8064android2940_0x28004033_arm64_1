package gj3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import fj3.u;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f247316d;

    public a(b bVar) {
        this.f247316d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/drawer/component/BackgroundMaskComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f247316d.f247320a;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/drawer/component/BackgroundMaskComponent$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
