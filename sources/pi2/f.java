package pi2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f327479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327480f;

    public f(FinderLiveOrderUI finderLiveOrderUI, String str, String str2) {
        this.f327478d = finderLiveOrderUI;
        this.f327479e = str;
        this.f327480f = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderUI$checkShop$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveOrderUI.C;
        FinderLiveOrderUI finderLiveOrderUI = this.f327478d;
        finderLiveOrderUI.getClass();
        i1 i1Var = new i1((Context) finderLiveOrderUI.getContext(), 1, true);
        String str = this.f327480f;
        i1Var.f198461i = new n(finderLiveOrderUI, str);
        i1Var.f198469q = new o(finderLiveOrderUI, str, this.f327479e);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/order/ui/FinderLiveOrderUI$checkShop$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
