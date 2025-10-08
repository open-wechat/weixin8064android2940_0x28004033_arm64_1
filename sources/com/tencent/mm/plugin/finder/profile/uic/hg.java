package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileAllFragment;

/* loaded from: classes2.dex */
public final class hg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116869d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116869d;
        if (!finderProfileTabUIC.m4(1)) {
            ag agVar = new ag(finderProfileTabUIC, 1);
            agVar.f329204b = 1;
            FinderProfileAllFragment finderProfileAllFragment = new FinderProfileAllFragment();
            int size = finderProfileTabUIC.T3().size();
            finderProfileAllFragment.f121580p = agVar.f116601k;
            finderProfileTabUIC.C3(size, agVar, finderProfileAllFragment, false);
        }
        return oh5.f0.f319900a;
    }
}
