package d35;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e2 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207852d;

    public e2(l2 l2Var) {
        this.f207852d = l2Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/SelectContactMainRecycleViewUIC$onCreate$1$1$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/SelectContactMainRecycleViewUIC$onCreate$1$1$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/SelectContactMainRecycleViewUIC$onCreate$1$1$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        l2 l2Var = this.f207852d;
        if (((WxLinearLayoutManager) ((oh5.n) l2Var.f207914g).getValue()).w() == 0) {
            View childAt = recyclerView.getChildAt(0);
            if (childAt != null) {
                if (childAt.getTop() == 0) {
                    l2Var.N3().t().setVisibility(8);
                } else {
                    l2Var.N3().t().setVisibility(0);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                l2Var.N3().t().setVisibility(8);
            }
        }
        try {
            l2Var.K3();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectContactMainRecycleViewUIC", th6, "checkUpdateFoldBtnFlow err", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/SelectContactMainRecycleViewUIC$onCreate$1$1$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
