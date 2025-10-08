package t42;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a8 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final RefreshLoadMoreLayout f360783d;

    /* renamed from: e */
    public final int f360784e;

    public a8(String tag, RefreshLoadMoreLayout rlLayout, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f360783d = rlLayout;
        this.f360784e = i16;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderLinearLoadMorePreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0 || i16 == 2) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderLinearLoadMorePreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            boolean z16 = false;
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f360783d;
            View refreshHeader = refreshLoadMoreLayout.getRefreshHeader();
            boolean z17 = !(refreshHeader != null && refreshHeader.getVisibility() == 0);
            if (iY != -1 && itemCount - iY <= this.f360784e && itemCount > 0 && z17) {
                z16 = true;
            }
            if (z16) {
                refreshLoadMoreLayout.J(true);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderLinearLoadMorePreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderLinearLoadMorePreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderLinearLoadMorePreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
