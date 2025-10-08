package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class rs implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f103088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f103089e;

    public rs(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16) {
        this.f103088d = refreshLoadMoreLayout;
        this.f103089e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f103088d.L(this.f103089e);
    }
}
