package b92;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa2.m0 f13279d;

    public g(wa2.m0 m0Var) {
        this.f13279d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$bindTuning$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wa2.m0 m0Var = this.f13279d;
        g72.a aVar = (g72.a) m0Var.l(g72.a.class);
        if (aVar != null) {
            aVar.O3(2);
        }
        g72.a aVar2 = (g72.a) m0Var.l(g72.a.class);
        if (aVar2 != null) {
            aVar2.N3(2, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KTVInteractiveWidget$bindTuning$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
