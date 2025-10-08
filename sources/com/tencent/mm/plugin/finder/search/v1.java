package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(FinderFeedSearchUI finderFeedSearchUI) {
        super(1);
        this.f118506d = finderFeedSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderFeedSearchUI finderFeedSearchUI = this.f118506d;
        t4 t4Var = finderFeedSearchUI.T;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.f118440l = it;
        FTSSearchView fTSSearchView = finderFeedSearchUI.f118099q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().p(it, null, true);
        finderFeedSearchUI.E = 2;
        finderFeedSearchUI.V = null;
        finderFeedSearchUI.H = 0;
        finderFeedSearchUI.i7();
        FinderFeedSearchUI.l7(this.f118506d, it, null, false, false, 14, null);
        return oh5.f0.f319900a;
    }
}
