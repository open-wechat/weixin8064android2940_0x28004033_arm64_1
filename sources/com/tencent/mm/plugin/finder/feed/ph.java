package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class ph extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f102876a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wh f102877b;

    public ph(RefreshLoadMoreLayout refreshLoadMoreLayout, wh whVar) {
        this.f102876a = refreshLoadMoreLayout;
        this.f102877b = whVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f102877b.f105122d.c();
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        this.f102876a.getRecyclerView().setItemAnimator(new androidx.recyclerview.widget.z());
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f102876a;
        RefreshLoadMoreLayout.u(refreshLoadMoreLayout, null, 1, null);
        refreshLoadMoreLayout.getRecyclerView().postDelayed(new oh(refreshLoadMoreLayout), 1000L);
    }
}
