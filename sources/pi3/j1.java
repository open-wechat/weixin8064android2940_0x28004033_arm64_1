package pi3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q1 f327603d;

    public j1(q1 q1Var) {
        this.f327603d = q1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoMosaicPlugin$initLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q1 q1Var = this.f327603d;
        qe0.z0 z0VarF3 = q1Var.D().F3();
        qe0.z0 z0Var = qe0.z0.f336004g;
        if (z0VarF3 == z0Var) {
            q1Var.D().U3(q1Var.f327646n, true);
        } else {
            q1Var.f327646n = q1Var.D().F3();
            q1Var.D().U3(z0Var, true);
        }
        yi3.h.c(yi3.h.f437076a, "KEY_CLICK_MOSAIC_COUNT", 0, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoMosaicPlugin$initLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
