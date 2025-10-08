package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117436d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117436d;
        return new com.tencent.mm.plugin.finder.profile.h(finderProfileFeedUIC.getActivity(), finderProfileFeedUIC.isSelfFlag(), 0, finderProfileFeedUIC.getDrawerMode(), true);
    }
}
