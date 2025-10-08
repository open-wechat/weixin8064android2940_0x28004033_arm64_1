package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class t5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiFeedLoader f102484d;

    public t5(FinderPoiFeedLoader finderPoiFeedLoader) {
        this.f102484d = finderPoiFeedLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderPoiFeedLoader finderPoiFeedLoader = this.f102484d;
        IResponse<sf2.j5> iResponse = finderPoiFeedLoader.f101688w;
        kotlin.jvm.internal.o.d(iResponse);
        finderPoiFeedLoader.notifyFetchDone(iResponse);
    }
}
