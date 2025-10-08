package com.tencent.mm.plugin.finder.view;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class ph implements s65.q1 {

    /* renamed from: d */
    public final FinderRefreshLayout f124802d;

    public ph(FinderRefreshLayout rlLayout) {
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f124802d = rlLayout;
    }

    public int a() {
        return 0;
    }

    public void b() {
    }

    public void onChanged() {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        b();
    }

    public void onItemRangeChanged(int i16, int i17) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemRangeChanged(i16 + a(), i17);
        }
        b();
    }

    public void onItemRangeInserted(int i16, int i17) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemRangeInserted(i16 + a(), i17);
        }
        b();
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemMoved(i16 + a(), i17 + a());
        }
        b();
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemRangeRemoved(i16 + a(), i17);
        }
        b();
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f124802d.f(true);
        b();
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f124802d.f(true);
        b();
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        int i16 = reason.f352595h;
        FinderRefreshLayout finderRefreshLayout = this.f124802d;
        if (i16 <= 0) {
            finderRefreshLayout.l();
        } else {
            finderRefreshLayout.k(true);
        }
        RecyclerView recyclerView = finderRefreshLayout.getRecyclerView();
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRefreshLayout$BaseViewActionCallback", "onPreFinishRefresh", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/view/FinderRefreshLayout$BaseViewActionCallback", "onPreFinishRefresh", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        b();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView = this.f124802d.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemRangeChanged(i16 + a(), i17, obj);
        }
        b();
    }
}
