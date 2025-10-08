package uc4;

import android.view.View;
import java.util.ArrayList;
import tb4.r1;
import tb4.s1;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f372125d;

    public i(n nVar) {
        this.f372125d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/PhotoEditColorPicker$checkInit$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f372125d.f372137g;
        if (fVar != null) {
            s1 s1Var = ((r1) fVar).f363300b;
            s1Var.f363312m = false;
            s1Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/PhotoEditColorPicker$checkInit$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
