package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchUI f118540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderContactSearchUI finderContactSearchUI) {
        super(1);
        this.f118540d = finderContactSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String suggestion = (String) obj;
        kotlin.jvm.internal.o.g(suggestion, "suggestion");
        FinderContactSearchUI finderContactSearchUI = this.f118540d;
        com.tencent.mm.sdk.platformtools.m2.j(finderContactSearchUI.f118074q, "onSuggestion Click :".concat(suggestion), null);
        FTSSearchView fTSSearchView = finderContactSearchUI.f118075r;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(suggestion, null);
        j4 j4Var = finderContactSearchUI.f118073J;
        if (j4Var != null) {
            j4Var.c(suggestion);
        }
        finderContactSearchUI.I = 4;
        finderContactSearchUI.V6(suggestion);
        return oh5.f0.f319900a;
    }
}
