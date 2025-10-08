package fq;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.emoji.panel.EmojiPanelRecyclerView;
import dq.u0;
import gq.x0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes10.dex */
public final class b extends t2 {

    /* renamed from: d */
    public final /* synthetic */ EmojiPanelRecyclerView f232683d;

    public b(EmojiPanelRecyclerView emojiPanelRecyclerView) {
        this.f232683d = emojiPanelRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/EmojiPanelRecyclerView$gifPerformanceMode$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            if (this.f232683d.getAdapter() instanceof vt4.a) {
                c2 adapter = this.f232683d.getAdapter();
                o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.search.ui.SimilarEmojiAdapter");
                ((vt4.a) adapter).f386134h = true;
            }
            RecyclerView.LayoutManager layoutManager = this.f232683d.getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int iW = ((GridLayoutManager) layoutManager).w();
            RecyclerView.LayoutManager layoutManager2 = this.f232683d.getLayoutManager();
            o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            int iY = ((GridLayoutManager) layoutManager2).y();
            ArrayList arrayList2 = new ArrayList();
            int i17 = 0;
            for (int i18 = iW; i18 <= iY; i18++) {
                if (i18 >= 1 && (this.f232683d.getAdapter() instanceof vt4.a)) {
                    c2 adapter2 = this.f232683d.getAdapter();
                    o.e(adapter2, "null cannot be cast to non-null type com.tencent.mm.search.ui.SimilarEmojiAdapter");
                    if (((vt4.a) adapter2).w(i18) instanceof dq.g) {
                        c2 adapter3 = this.f232683d.getAdapter();
                        o.e(adapter3, "null cannot be cast to non-null type com.tencent.mm.search.ui.SimilarEmojiAdapter");
                        u0 u0VarW = ((vt4.a) adapter3).w(i18);
                        o.e(u0VarW, "null cannot be cast to non-null type com.tencent.mm.emoji.model.panel.EmojiItem");
                        arrayList2.add(((dq.g) u0VarW).f215331b);
                    }
                }
                if (this.f232683d.o0(i18) instanceof x0) {
                    i17++;
                    h3 h3VarO0 = this.f232683d.o0(i18);
                    o.e(h3VarO0, "null cannot be cast to non-null type com.tencent.mm.emoji.panel.adapter.SimilarEmojiNormalViewHolder");
                    t0 t0Var = (t0) t0.f344539d;
                    t0Var.getClass();
                    t0Var.z(new a((x0) h3VarO0), i17 / 2, false);
                }
            }
            if (this.f232683d.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String() == 1) {
                if (iW != 0) {
                    iW--;
                }
                ((t0) t0.f344539d).g(new ut4.b(iW + arrayList2.size(), arrayList2));
            }
        } else if ((i16 == 1 || i16 == 2) && (this.f232683d.getAdapter() instanceof vt4.a)) {
            c2 adapter4 = this.f232683d.getAdapter();
            o.e(adapter4, "null cannot be cast to non-null type com.tencent.mm.search.ui.SimilarEmojiAdapter");
            if (((vt4.a) adapter4).f386134h) {
                c2 adapter5 = this.f232683d.getAdapter();
                o.e(adapter5, "null cannot be cast to non-null type com.tencent.mm.search.ui.SimilarEmojiAdapter");
                ((vt4.a) adapter5).f386134h = false;
                RecyclerView.LayoutManager layoutManager3 = this.f232683d.getLayoutManager();
                o.e(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                RecyclerView.LayoutManager layoutManager4 = this.f232683d.getLayoutManager();
                o.e(layoutManager4, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                int iY2 = ((GridLayoutManager) layoutManager4).y();
                for (int iW2 = ((GridLayoutManager) layoutManager3).w(); iW2 <= iY2; iW2++) {
                    if (this.f232683d.o0(iW2) instanceof x0) {
                        h3 h3VarO02 = this.f232683d.o0(iW2);
                        o.e(h3VarO02, "null cannot be cast to non-null type com.tencent.mm.emoji.panel.adapter.SimilarEmojiNormalViewHolder");
                        ((x0) h3VarO02).f255288g.pause();
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/EmojiPanelRecyclerView$gifPerformanceMode$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        di5.a loadMoreCall;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/EmojiPanelRecyclerView$gifPerformanceMode$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        int childCount = gridLayoutManager != null ? gridLayoutManager.getChildCount() : 0;
        int itemCount = gridLayoutManager != null ? gridLayoutManager.getItemCount() : 0;
        int iW = gridLayoutManager != null ? gridLayoutManager.w() : 0;
        if (childCount + iW >= itemCount && iW >= 0 && (loadMoreCall = this.f232683d.getLoadMoreCall()) != null) {
            loadMoreCall.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/EmojiPanelRecyclerView$gifPerformanceMode$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
