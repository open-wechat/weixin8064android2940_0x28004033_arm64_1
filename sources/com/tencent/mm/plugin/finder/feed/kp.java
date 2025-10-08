package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class kp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tp f101350d;

    public kp(tp tpVar) {
        this.f101350d = tpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseFeedLoader.requestLoadMore$default(this.f101350d.f103244f.n(), false, 1, null);
    }
}
