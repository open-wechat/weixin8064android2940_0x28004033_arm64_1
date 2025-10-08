package gi2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ld2.w0;

/* loaded from: classes9.dex */
public final class b extends t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderParentRecyclerView f247260d;

    public b(FinderParentRecyclerView finderParentRecyclerView) {
        this.f247260d = finderParentRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            int i17 = FinderParentRecyclerView.f115296i2;
            StringBuilder sb6 = new StringBuilder("dispatchChildFling isScrollEnd: ");
            FinderParentRecyclerView finderParentRecyclerView = this.f247260d;
            sb6.append(finderParentRecyclerView.g1());
            sb6.append(" velocityY: ");
            sb6.append(finderParentRecyclerView.f115301g2);
            m2.j("FinderParentRecyclerView", sb6.toString(), null);
            if (finderParentRecyclerView.g1()) {
                finderParentRecyclerView.setCanScrollVertically(false);
                int i18 = finderParentRecyclerView.f115301g2;
                if (i18 != 0) {
                    w0 w0Var = finderParentRecyclerView.f115297c2;
                    double dA = w0Var.a(i18);
                    double d16 = finderParentRecyclerView.totalDy;
                    if (dA > d16) {
                        int iB = w0Var.b(dA - d16);
                        FinderChildRecyclerView finderChildRecyclerViewF1 = finderParentRecyclerView.f1();
                        if (finderChildRecyclerViewF1 != null) {
                            finderChildRecyclerViewF1.startNestedScroll(2);
                            finderChildRecyclerViewF1.q0(0, iB);
                            m2.j("FinderParentRecyclerView", "childFling " + iB, null);
                        }
                    }
                }
            }
            finderParentRecyclerView.totalDy = 0;
            finderParentRecyclerView.f115301g2 = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        FinderParentRecyclerView finderParentRecyclerView = this.f247260d;
        if (finderParentRecyclerView.isStartFling) {
            finderParentRecyclerView.setTotalDy(0);
            finderParentRecyclerView.setStartFling(false);
        }
        finderParentRecyclerView.setTotalDy(finderParentRecyclerView.getTotalDy() + i17);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
