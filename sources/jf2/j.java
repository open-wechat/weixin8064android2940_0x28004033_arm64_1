package jf2;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.o3;
import s65.q3;

/* loaded from: classes2.dex */
public final class j extends o3 {

    /* renamed from: a */
    public final /* synthetic */ p f279630a;

    public j(p pVar) {
        this.f279630a = pVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        BaseFeedLoader.requestLoadMore$default(this.f279630a.f279642b.f279627d, false, 1, null);
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f279630a.a(false);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        this.f279630a.f279642b.f279627d.requestRefresh();
    }

    @Override // s65.o3
    public void e(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        p pVar = this.f279630a;
        RefreshLoadMoreLayout refreshLoadMoreLayout = pVar.f279644d;
        kotlin.jvm.internal.o.f(refreshLoadMoreLayout, "<get-rfLayout>(...)");
        RefreshLoadMoreLayout.u(refreshLoadMoreLayout, null, 1, null);
        pVar.a(false);
    }
}
