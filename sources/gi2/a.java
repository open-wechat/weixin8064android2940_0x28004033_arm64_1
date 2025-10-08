package gi2;

import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ld2.w0;

/* loaded from: classes9.dex */
public final class a extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderChildRecyclerView f247259d;

    public a(FinderChildRecyclerView finderChildRecyclerView) {
        this.f247259d = finderChildRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        int i17;
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nest/FinderChildRecyclerView$initScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            FinderChildRecyclerView finderChildRecyclerView = this.f247259d;
            if (finderChildRecyclerView.mFinderParentRecyclerView == null) {
                ViewParent parent = finderChildRecyclerView.getParent();
                while (true) {
                    z16 = parent instanceof FinderParentRecyclerView;
                    if (z16) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                finderChildRecyclerView.mFinderParentRecyclerView = z16 ? (FinderParentRecyclerView) parent : null;
            }
            FinderParentRecyclerView finderParentRecyclerView = finderChildRecyclerView.mFinderParentRecyclerView;
            if (finderParentRecyclerView != null && finderChildRecyclerView.f1() && (i17 = finderChildRecyclerView.f115292d2) != 0) {
                w0 w0Var = finderChildRecyclerView.f115291c2;
                double dA = w0Var.a(i17);
                if (dA > Math.abs(finderChildRecyclerView.totalDy)) {
                    finderParentRecyclerView.q0(0, -w0Var.b(dA + finderChildRecyclerView.totalDy));
                }
                finderChildRecyclerView.totalDy = 0;
                finderChildRecyclerView.f115292d2 = 0;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nest/FinderChildRecyclerView$initScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nest/FinderChildRecyclerView$initScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        FinderChildRecyclerView finderChildRecyclerView = this.f247259d;
        if (finderChildRecyclerView.isStartFling) {
            finderChildRecyclerView.setTotalDy(0);
            finderChildRecyclerView.setStartFling(false);
        }
        finderChildRecyclerView.setTotalDy(finderChildRecyclerView.getTotalDy() + i17);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nest/FinderChildRecyclerView$initScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
