package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class lb implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostSelectContactUI f104506a;

    public lb(FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        this.f104506a = finderLivePostSelectContactUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        FinderLivePostSelectContactUI finderLivePostSelectContactUI = this.f104506a;
        if (i16 == 0 && fVar.f66521b == 0) {
            finderLivePostSelectContactUI.finish();
            finderLivePostSelectContactUI.overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
            finderLivePostSelectContactUI.o7();
            finderLivePostSelectContactUI.S6().notifyDataSetChanged();
        } else {
            int i17 = FinderLivePostSelectContactUI.P;
            finderLivePostSelectContactUI.o7();
            tw4.u7.g(finderLivePostSelectContactUI.getContext(), finderLivePostSelectContactUI.getContext().getResources().getString(R.string.e_i));
        }
        return oh5.f0.f319900a;
    }
}
