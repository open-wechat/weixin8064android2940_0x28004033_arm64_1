package ph2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.i52;

/* loaded from: classes9.dex */
public final class a extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f327325d;

    public a(b bVar) {
        this.f327325d = bVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/preload/nextpage/NearbyNextPagePreload$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/preload/nextpage/NearbyNextPagePreload$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/preload/nextpage/NearbyNextPagePreload$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        b bVar = this.f327325d;
        bVar.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
        c2 adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        int[] iArr = new int[2];
        finderStaggeredGridLayoutManager.u(new int[2]);
        finderStaggeredGridLayoutManager.v(iArr);
        int i18 = iArr[1];
        if (i18 != -1 && itemCount - i18 <= bVar.f327331f && i17 > 0) {
            StringBuilder sb6 = new StringBuilder("startPreload tabId:");
            i52 i52Var = bVar.f327327b;
            sb6.append(i52Var != null ? Integer.valueOf(i52Var.getInteger(0)) : null);
            sb6.append('-');
            sb6.append(i52Var != null ? i52Var.getString(1) : null);
            String string = sb6.toString();
            String str = bVar.f327329d;
            m2.j(str, string, null);
            boolean z16 = bVar.f327330e;
            if (!z16) {
                m2.j(str, "startPreload return for open:" + z16, null);
            } else if (!bVar.f327332g) {
                m2.j(str, "startPreload return for hasInitDone:" + bVar.f327332g, null);
            } else if (bVar.f327333h) {
                m2.j(str, "startPreload return for isPreloading:" + bVar.f327333h, null);
            } else if (!bVar.f327334i) {
                m2.j(str, "startPreload return for hasMore:" + bVar.f327334i, null);
            } else if (bVar.f327335j) {
                m2.j(str, "startPreload return for isRefreshing:" + bVar.f327335j, null);
            } else if (cg2.a.f23645a.a("startPreload next page", i52Var, bVar.f327328c)) {
                bVar.f327326a.requestLoadMore(i52Var);
                bVar.f327333h = true;
                bVar.f327336k = System.currentTimeMillis();
            } else {
                m2.j(str, "startPreload return for canStartPreload", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/preload/nextpage/NearbyNextPagePreload$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
