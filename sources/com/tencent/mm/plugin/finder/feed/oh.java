package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class oh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f102791d;

    public oh(RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f102791d = refreshLoadMoreLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f102791d.getRecyclerView().setItemAnimator(new androidx.recyclerview.widget.z());
    }
}
