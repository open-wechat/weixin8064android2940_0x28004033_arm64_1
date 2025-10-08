package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.yx;

/* loaded from: classes2.dex */
public final class pd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ td f98553d;

    public pd(td tdVar) {
        this.f98553d = tdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderTimelineFeedLoader finderTimelineFeedLoader = ((yx) this.f98553d.f98903e).C;
        int i16 = td.f98902h;
        finderTimelineFeedLoader.remove(td.f98901g, true);
    }
}
