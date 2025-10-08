package uk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f373773d;

    public k1(s1 s1Var) {
        this.f373773d = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f373773d;
        s1Var.d();
        s1.a(s1Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
