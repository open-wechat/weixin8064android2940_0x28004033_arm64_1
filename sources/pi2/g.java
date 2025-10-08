package pi2;

import android.view.View;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327482d;

    public g(FinderLiveOrderUI finderLiveOrderUI) {
        this.f327482d = finderLiveOrderUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderUI$checkShop$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327482d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderUI$checkShop$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
