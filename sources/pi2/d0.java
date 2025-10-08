package pi2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderSearchUI;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.plugin.finder.order.ui.OrderTabView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OrderTabView f327471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f327472e;

    public d0(OrderTabView orderTabView, Activity activity) {
        this.f327471d = orderTabView;
        this.f327472e = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/OrderTabView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.setClass(this.f327471d.getContext(), FinderLiveOrderSearchUI.class);
        Activity activity = this.f327472e;
        intent.putExtra("ORDER_REPORT_STRUCT", activity.getIntent().getByteArrayExtra("ORDER_REPORT_STRUCT"));
        FinderLiveOrderUI finderLiveOrderUI = activity instanceof FinderLiveOrderUI ? (FinderLiveOrderUI) activity : null;
        if (finderLiveOrderUI != null) {
            intent.putExtra("FROM_APP_ID", finderLiveOrderUI.f115336y);
        }
        Activity activity2 = this.f327472e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/ui/OrderTabView$initView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity2, "com/tencent/mm/plugin/finder/order/ui/OrderTabView$initView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/OrderTabView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
