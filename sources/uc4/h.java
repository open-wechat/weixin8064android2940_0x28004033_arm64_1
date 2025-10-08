package uc4;

import android.view.View;
import java.util.ArrayList;
import tb4.r1;
import ui3.y;
import ui3.z;

/* loaded from: classes7.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f372124d;

    public h(n nVar) {
        this.f372124d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/PhotoEditColorPicker$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f372124d.f372137g;
        if (fVar != null) {
            z.p(((r1) fVar).f363299a, y.J1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/PhotoEditColorPicker$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
