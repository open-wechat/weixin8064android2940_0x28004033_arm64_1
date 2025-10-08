package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class ri implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderProfileTingAudioUIC f117300a;

    public ri(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        this.f117300a = finderProfileTingAudioUIC;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = this.f117300a.f116551o;
        if (finderProfileTingAudioListLoader != null) {
            return BaseFeedLoader.requestLoadMore$default(finderProfileTingAudioListLoader, false, 1, null);
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }
}
