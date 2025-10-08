package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class li extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioUIC f117102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        super(0);
        this.f117102d = finderProfileTingAudioUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTingAudioUIC finderProfileTingAudioUIC = this.f117102d;
        FinderRefreshLayout rlLayout = finderProfileTingAudioUIC.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new ki(finderProfileTingAudioUIC, rlLayout);
    }
}
