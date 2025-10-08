package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104131d;

    public r(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104131d = finderCommentImageFlowUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list = (List) obj;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104131d;
        WxRefreshLayout wxRefreshLayout = finderCommentImageFlowUI.f104025s;
        i75.c loadMoreFooter = wxRefreshLayout != null ? wxRefreshLayout.getLoadMoreFooter() : null;
        LoadMoreFooter loadMoreFooter2 = loadMoreFooter instanceof LoadMoreFooter ? (LoadMoreFooter) loadMoreFooter : null;
        if (loadMoreFooter2 != null) {
            loadMoreFooter2.setOnRefreshStateNone(new q(finderCommentImageFlowUI, loadMoreFooter2));
        }
        if (finderCommentImageFlowUI.U6().f104064q) {
            WxRefreshLayout wxRefreshLayout2 = finderCommentImageFlowUI.f104025s;
            if (wxRefreshLayout2 != null) {
                wxRefreshLayout2.f(true);
            }
        } else {
            WxRefreshLayout wxRefreshLayout3 = finderCommentImageFlowUI.f104025s;
            if (wxRefreshLayout3 != null) {
                wxRefreshLayout3.h();
            }
        }
        int size = finderCommentImageFlowUI.U6().f104061n.size();
        if (true ^ list.isEmpty()) {
            finderCommentImageFlowUI.U6().f104061n.addAll(list);
            WxRecyclerAdapter wxRecyclerAdapter = finderCommentImageFlowUI.f104027u;
            if (wxRecyclerAdapter != null) {
                int iX = wxRecyclerAdapter.X() + size;
                wxRecyclerAdapter.notifyItemRangeInserted(iX, list.size());
                RecyclerView recyclerView = finderCommentImageFlowUI.f104024r;
                if (recyclerView != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(iX));
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$collectFlows$1$1", "emit", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$collectFlows$1$1", "emit", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Undefined", "smoothScrollToPosition", "(I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
