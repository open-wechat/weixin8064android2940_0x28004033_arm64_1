package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class wt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f105160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f105161e;

    public wt(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16) {
        this.f105160d = refreshLoadMoreLayout;
        this.f105161e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f105160d.L(this.f105161e);
    }
}
