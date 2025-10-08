package com.tencent.mm.plugin.finder.view;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e4 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderColumnFrameLayout f124100d;

    /* renamed from: e */
    public final /* synthetic */ FinderRecyclerView f124101e;

    public e4(FinderColumnFrameLayout finderColumnFrameLayout, FinderRecyclerView finderRecyclerView) {
        this.f124100d = finderColumnFrameLayout;
        this.f124101e = finderRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        View viewF;
        int itemViewType;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$4$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderColumnFrameLayout finderColumnFrameLayout = this.f124100d;
        if (finderColumnFrameLayout.getCurrentStats() != i16) {
            finderColumnFrameLayout.setLastState(finderColumnFrameLayout.getCurrentStats());
            finderColumnFrameLayout.setCurrentStats(i16);
        }
        if (finderColumnFrameLayout.getCurrentStats() == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && (viewF = finderColumnFrameLayout.f123125e.f(linearLayoutManager)) != null) {
                int position = linearLayoutManager.getPosition(viewF);
                com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "handlePageSnapped position:" + finderColumnFrameLayout.f123131n + ", curPosition:" + position + ", lastPosition:" + finderColumnFrameLayout.getLastSnappedPosition(), null);
                if (position != finderColumnFrameLayout.getLastSnappedPosition()) {
                    finderColumnFrameLayout.setLastSnappedPosition(position);
                    to2.s sVar = finderColumnFrameLayout.f123130m;
                    if (sVar != null) {
                        sVar.A3(finderColumnFrameLayout.getLastSnappedPosition());
                    }
                    androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                    WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                    if (wxRecyclerAdapter != null && ((itemViewType = wxRecyclerAdapter.getItemViewType(position)) == 4 || itemViewType == 9)) {
                        this.f124101e.post(new d4(finderColumnFrameLayout));
                    }
                }
            }
            finderColumnFrameLayout.setDraggingDistance(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$4$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$4$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            if (!layoutManager.getF92972n()) {
                i16 = i17;
            }
            FinderColumnFrameLayout finderColumnFrameLayout = this.f124100d;
            if (finderColumnFrameLayout.getCurrentStats() == 1) {
                finderColumnFrameLayout.setDraggingDistance(finderColumnFrameLayout.getDraggingDistance() + i16);
                int draggingDistance = finderColumnFrameLayout.getDraggingDistance();
                int i18 = finderColumnFrameLayout.f123134q;
                if (draggingDistance < 0 || Math.abs(finderColumnFrameLayout.getDraggingDistance()) > (i18 / 2) - finderColumnFrameLayout.f123133p) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "handleOnScrolled draggingDistance:" + finderColumnFrameLayout.getDraggingDistance() + " offset:" + i16 + " widthPixels:" + i18, null);
                    finderColumnFrameLayout.setDraggingDistance(0);
                    finderColumnFrameLayout.setLastSnappedPosition(-1);
                    recyclerView.post(new c4(finderColumnFrameLayout));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderColumnFrameLayout", "handleOnScrolled x draggingDistance:" + finderColumnFrameLayout.getDraggingDistance() + " offset:" + i16 + " widthPixels:" + i18, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderColumnFrameLayout$bindColumn$4$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
