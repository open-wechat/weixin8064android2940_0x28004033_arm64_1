package jc2;

import ah0.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f279104d;

    public h(j jVar) {
        this.f279104d = jVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/multistream/panel/preview/MultiStreamAutoPlayerManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        m2.j("MultiStreamAutoPlay", "onScrollStateChanged newState:" + i16, null);
        if (i16 == 0) {
            j jVar = this.f279104d;
            jVar.getClass();
            m2.j("MultiStreamAutoPlay", "checkAutoPlay", null);
            q3 q3Var = jVar.f279114i;
            Runnable runnable = jVar.f279115j;
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 0L);
        } else if (i16 == 2) {
            v.T(100L, new g(recyclerView));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/multistream/panel/preview/MultiStreamAutoPlayerManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/multistream/panel/preview/MultiStreamAutoPlayerManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        j jVar = this.f279104d;
        RecyclerView.LayoutManager layoutManager = jVar.f279108c.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        finderStaggeredGridLayoutManager.u(iArr);
        finderStaggeredGridLayoutManager.v(iArr2);
        for (int i18 = 0; i18 < 2; i18++) {
            jVar.b(iArr[i18]);
        }
        for (int i19 = 0; i19 < 2; i19++) {
            jVar.b(iArr2[i19]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/multistream/panel/preview/MultiStreamAutoPlayerManager$onScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
