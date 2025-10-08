package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileFeedFragment;

/* loaded from: classes2.dex */
public final class lg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f117099d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f117099d;
        if (!finderProfileTabUIC.m4(2)) {
            ag agVar = new ag(finderProfileTabUIC, 2);
            agVar.f329204b = 10;
            FinderProfileFeedFragment finderProfileFeedFragment = new FinderProfileFeedFragment();
            int size = finderProfileTabUIC.T3().size();
            finderProfileFeedFragment.f121580p = agVar.f116601k;
            finderProfileTabUIC.C3(size, agVar, finderProfileFeedFragment, false);
        }
        return oh5.f0.f319900a;
    }
}
