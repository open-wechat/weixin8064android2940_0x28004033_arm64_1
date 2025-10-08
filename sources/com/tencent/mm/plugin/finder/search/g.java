package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI) {
        super(1);
        this.f118257d = finderContactSearchIncludeFollowUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI = this.f118257d;
        FTSSearchView fTSSearchView = finderContactSearchIncludeFollowUI.f118054e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(it, null);
        finderContactSearchIncludeFollowUI.Q6(it);
        return oh5.f0.f319900a;
    }
}
