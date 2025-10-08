package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class hf extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ rf f116868a;

    public hf(rf rfVar) {
        this.f116868a = rfVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        BaseFeedLoader.requestLoadMore$default(this.f116868a.B3(), false, 1, null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        this.f116868a.B3().requestRefresh();
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RecyclerView recyclerView = this.f116868a.D3().getRecyclerView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileShopUIC$onCreate$1", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileShopUIC$onCreate$1", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "Undefined", "scrollToPosition", "(I)V");
    }
}
