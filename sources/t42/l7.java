package t42;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l7 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final String f361074d;

    /* renamed from: e */
    public final k7 f361075e;

    /* renamed from: f */
    public int f361076f;

    public l7(String tag, k7 callback) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361074d = tag;
        this.f361075e = callback;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderFlowPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0 || i16 == 2) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = layoutManager instanceof FinderStaggeredGridLayoutManager ? (FinderStaggeredGridLayoutManager) layoutManager : null;
            if (finderStaggeredGridLayoutManager == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderFlowPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            int i17 = finderStaggeredGridLayoutManager.f7602d;
            int[] iArr = new int[i17];
            int[] iArr2 = new int[i17];
            finderStaggeredGridLayoutManager.u(iArr);
            finderStaggeredGridLayoutManager.v(iArr2);
            int i18 = iArr2[1];
            int iIntValue = this.f361076f;
            if (iIntValue <= 0) {
                iIntValue = ((Number) a20.f118939a.c0().p()).intValue() - 1;
            }
            k7 k7Var = this.f361075e;
            boolean zA = k7Var.a();
            boolean z16 = i18 != -1 && (itemCount + (-1)) - i18 <= iIntValue && itemCount > 0 && zA;
            com.tencent.mm.sdk.platformtools.m2.j(this.f361074d, "checkPreload: preloadSuccess = " + (z16 ? k7Var.b(true) : false) + ", enablePreload = " + z16 + ", newState = " + i16 + ", firstPos = " + iArr[0] + ", endPos = " + i18 + ", preloadThreshold = " + iIntValue + ", customPreloadThreshold=" + this.f361076f + ", itemCount = " + itemCount + ", refreshProgressIsGone=" + zA, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderFlowPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderFlowPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderFlowPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
