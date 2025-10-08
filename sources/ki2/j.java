package ki2;

import android.view.View;
import com.tencent.mm.plugin.finder.order.OrderTabFragment;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OrderTabFragment f289927d;

    public j(OrderTabFragment orderTabFragment) {
        this.f289927d = orderTabFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = OrderTabFragment.f115309z;
        this.f289927d.X();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
