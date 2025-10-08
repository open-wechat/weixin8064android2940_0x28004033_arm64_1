package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class je extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(0);
        this.f116996d = finderProfileReplayLiveUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f116996d;
        return new com.tencent.mm.plugin.finder.profile.h(finderProfileReplayLiveUIC.getActivity(), finderProfileReplayLiveUIC.isSelfFlag(), 2, false, false, 24, null);
    }
}
