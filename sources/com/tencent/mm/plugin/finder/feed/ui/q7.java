package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104652a;

    public q7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        this.f104652a = finderLiveAnchorCommentManagerUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI = this.f104652a;
        if (i16 == 0 && fVar.f66521b == 0) {
            tw4.u7.h(finderLiveAnchorCommentManagerUI.getContext(), finderLiveAnchorCommentManagerUI.getContext().getResources().getString(R.string.dtb));
        } else {
            tw4.u7.g(finderLiveAnchorCommentManagerUI.getContext(), finderLiveAnchorCommentManagerUI.getContext().getResources().getString(R.string.dtd));
        }
        int i17 = FinderLiveAnchorCommentManagerUI.G;
        finderLiveAnchorCommentManagerUI.W6();
        return oh5.f0.f319900a;
    }
}
