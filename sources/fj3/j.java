package fj3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f229807d;

    public j(u uVar) {
        this.f229807d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer$initHeaderContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!dw4.b.f216875a.g(true)) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer$initHeaderContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            MMCustomDraggableLayout.a(this.f229807d, false, 1, null);
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer$initHeaderContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
