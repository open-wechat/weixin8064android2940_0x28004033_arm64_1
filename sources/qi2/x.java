package qi2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f337453d;

    public x(j0 j0Var) {
        this.f337453d = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f337453d.D3().s();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/paidcollection/FinderPaidCollectionHeaderUIC$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
