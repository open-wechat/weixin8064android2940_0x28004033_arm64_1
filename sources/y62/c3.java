package y62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f430341d;

    public c3(h3 h3Var) {
        this.f430341d = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ju.f431037w.a(3, null);
        h3 h3Var = this.f430341d;
        h3Var.getClass();
        ld2.u.p(h3Var, null, null, new g3(h3Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/FinderLiveShoppingQuestionController$changeToInputMode$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
