package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.live.loader.FinderProfileLiveUserPageLoader;

/* loaded from: classes2.dex */
public final class ge extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(0);
        this.f116821d = finderProfileReplayLiveUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f116821d;
        String username = finderProfileReplayLiveUIC.getUsername();
        kotlin.jvm.internal.o.d(username);
        return new FinderProfileLiveUserPageLoader(username, np2.c.e(finderProfileReplayLiveUIC.getContext()), true, finderProfileReplayLiveUIC.getContextObj());
    }
}
