package sk2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public float f356961d = 100.0f;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f356962e;

    public f(j jVar) {
        this.f356962e = jVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        FinderVideoLayout finderVideoLayout;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC$initViews$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            j jVar = this.f356962e;
            RecyclerView recyclerView2 = jVar.f356981g;
            RecyclerView.LayoutManager layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iY = ((LinearLayoutManager) layoutManager).y();
            if (jVar.f356980f && jVar.f356987p > 0 && iY == 0 && (finderVideoLayout = jVar.f356982h) != null && !finderVideoLayout.K()) {
                finderVideoLayout.N();
            }
            jVar.f356987p = iY;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC$initViews$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC$initViews$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        float f16 = this.f356961d - (i17 / 5.0f);
        this.f356961d = f16;
        float fA = a4.a.a(f16, 0.0f, 100.0f);
        this.f356961d = fA;
        if (fA <= 0.0f) {
            this.f356962e.K3(fA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC$initViews$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
