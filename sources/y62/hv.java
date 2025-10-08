package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class hv implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ iv f430861d;

    public hv(iv ivVar) {
        this.f430861d = ivVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/MsgBoxShowController$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f430861d.f430933n;
        if (v1Var != null) {
            v1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/MsgBoxShowController$showBottomSheet$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
