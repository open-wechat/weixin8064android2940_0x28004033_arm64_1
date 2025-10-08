package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchUI f118234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(FinderMixSearchUI finderMixSearchUI) {
        super(1);
        this.f118234d = finderMixSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String query = (String) obj;
        kotlin.jvm.internal.o.g(query, "query");
        FinderMixSearchUI finderMixSearchUI = this.f118234d;
        t4 t4Var = finderMixSearchUI.f118148t;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.f118440l = query;
        FTSSearchView fTSSearchView = finderMixSearchUI.f118145q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(query, null);
        FinderMixSearchPresenter finderMixSearchPresenter = finderMixSearchUI.presenter;
        if (finderMixSearchPresenter != null) {
            finderMixSearchPresenter.s(query, 2, false, null, finderMixSearchUI.f118150v);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }
}
