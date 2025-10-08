package com.tencent.mm.plugin.finder.ui.conv;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.z;

/* loaded from: classes9.dex */
public final class f extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f121339d;

    public f(k kVar) {
        this.f121339d = kVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = layoutManager instanceof FinderStaggeredGridLayoutManager ? (FinderStaggeredGridLayoutManager) layoutManager : null;
        if (finderStaggeredGridLayoutManager == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        int[] iArr = new int[finderStaggeredGridLayoutManager.f7602d];
        finderStaggeredGridLayoutManager.u(iArr);
        Integer numE0 = z.e0(iArr);
        int i18 = 0;
        int iIntValue = numE0 != null ? numE0.intValue() : 0;
        k kVar = this.f121339d;
        Iterator it = kVar.f121347c.f121335d.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                c0.p();
                throw null;
            }
            c75.c cVar = (c75.c) next;
            m mVar = cVar instanceof m ? (m) cVar : null;
            if (mVar != null && iIntValue >= i18) {
                TextView textView = kVar.f121359o;
                if (textView == null) {
                    o.o("dateHeaderTv");
                    throw null;
                }
                textView.setText(com.tencent.mm.ui.gridviewheaders.a.e().c(new Date(mVar.f121362d), kVar.f121345a));
            }
            i18 = i19;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback$initCenter$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
