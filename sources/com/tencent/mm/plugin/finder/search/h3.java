package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchUI f118274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(FinderMixSearchUI finderMixSearchUI) {
        super(1);
        this.f118274d = finderMixSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String suggestion = (String) obj;
        kotlin.jvm.internal.o.g(suggestion, "suggestion");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMixSearchUI", "onSuggestion Click :".concat(suggestion), null);
        FinderMixSearchUI finderMixSearchUI = this.f118274d;
        FTSSearchView fTSSearchView = finderMixSearchUI.f118145q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(suggestion, null);
        j4 j4Var = finderMixSearchUI.f118147s;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(suggestion);
        FinderMixSearchPresenter finderMixSearchPresenter = finderMixSearchUI.presenter;
        if (finderMixSearchPresenter != null) {
            finderMixSearchPresenter.s(suggestion, 4, false, null, finderMixSearchUI.f118150v);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }
}
