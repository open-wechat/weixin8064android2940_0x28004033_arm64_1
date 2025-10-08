package pi2;

import android.view.View;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderSearchUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveOrderSearchUI f327465d;

    public a(FinderLiveOrderSearchUI finderLiveOrderSearchUI) {
        this.f327465d = finderLiveOrderSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveOrderSearchUI finderLiveOrderSearchUI = this.f327465d;
        finderLiveOrderSearchUI.U6(finderLiveOrderSearchUI.A);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderSearchUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
