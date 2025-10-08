package t42;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c8 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final WxRefreshLayout f360831d;

    /* renamed from: e, reason: collision with root package name */
    public final int f360832e;

    public c8(String tag, WxRefreshLayout rlLayout, int i16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f360831d = rlLayout;
        this.f360832e = i16;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderNewLinearPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0 || i16 == 2) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderNewLinearPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (iY != -1 && itemCount - iY <= this.f360832e && itemCount > 0) {
                this.f360831d.v();
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[2];
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            lVarArr[0] = new oh5.l("finder_context_id", strC);
            Context context = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            lVarArr[1] = new oh5.l("comment_scene", Integer.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m));
            ((kq1.a) vVar).gc("more_recommend_module", "view_slide_down", ph5.c1.j(lVarArr), 1, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderNewLinearPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderNewLinearPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderNewLinearPreloadListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
