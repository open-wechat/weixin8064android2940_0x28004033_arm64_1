package xq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f426774d;

    public v3(w3 w3Var) {
        this.f426774d = w3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fj3.u uVar = this.f426774d.f247320a;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent$getView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
