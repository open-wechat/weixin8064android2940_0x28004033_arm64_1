package l32;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f295545d;

    public f(w wVar) {
        this.f295545d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f295545d.F.s();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC$initViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
