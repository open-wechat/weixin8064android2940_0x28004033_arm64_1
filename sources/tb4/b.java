package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f363039d;

    public b(n nVar) {
        this.f363039d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f363039d;
        nVar.f363211u = false;
        nVar.f363200g.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/CompositionEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
