package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f393063d;

    public s0(v0 v0Var) {
        this.f393063d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q0 q0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingHeaderViewHolder$update$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0 v0Var = this.f393063d;
        if (v0Var.f393122n == p0.f393032d && (q0Var = v0Var.f393116e) != null) {
            ((uk2.m) q0Var).f373781a.J(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingHeaderViewHolder$update$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
