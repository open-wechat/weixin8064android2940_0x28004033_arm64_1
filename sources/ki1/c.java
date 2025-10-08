package ki1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallRecyclerView f289696d;

    public c(ContentFloatBallRecyclerView contentFloatBallRecyclerView) {
        this.f289696d = contentFloatBallRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            ie0.a.h(this, "com/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iW = linearLayoutManager.w();
        boolean z16 = linearLayoutManager.y() == linearLayoutManager.getItemCount() - 1 && !recyclerView.canScrollHorizontally(1);
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f289696d;
        if (z16) {
            contentFloatBallRecyclerView.f87995k2 = true;
            contentFloatBallRecyclerView.f87996l2 = false;
            contentFloatBallRecyclerView.f87991g2 = false;
        } else {
            if (iW == 0 && !recyclerView.canScrollHorizontally(-1)) {
                contentFloatBallRecyclerView.f87991g2 = false;
                contentFloatBallRecyclerView.f87995k2 = false;
                contentFloatBallRecyclerView.f87996l2 = true;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/ContentFloatBallRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
