package vi3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c6 f382814d;

    public z5(c6 c6Var) {
        this.f382814d = c6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin$initLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        li3.a.I3(this.f382814d.f382491d, 10, 0, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin$initLogic$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
