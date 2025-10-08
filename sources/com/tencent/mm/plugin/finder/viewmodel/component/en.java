package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class en implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pn f126251d;

    public en(pn pnVar) {
        this.f126251d = pnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseFeedLoader.requestLoadMore$default(this.f126251d.F3(), false, 1, null);
    }
}
