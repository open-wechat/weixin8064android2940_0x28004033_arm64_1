package wk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f392944d;

    public k0(m0 m0Var) {
        this.f392944d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f392944d.f392964c;
        if (q0Var != null) {
            ((uk2.m) q0Var).a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingAnchorManageHeaderHolder$update$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
