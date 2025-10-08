package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingSongListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class sj implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ yj f117330a;

    public sj(yj yjVar) {
        this.f117330a = yjVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        FinderProfileTingSongListLoader finderProfileTingSongListLoader = this.f117330a.f117533o;
        if (finderProfileTingSongListLoader != null) {
            return BaseFeedLoader.requestLoadMore$default(finderProfileTingSongListLoader, false, 1, null);
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }
}
