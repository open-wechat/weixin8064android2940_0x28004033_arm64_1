package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchUI f118525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderContactSearchUI finderContactSearchUI) {
        super(1);
        this.f118525d = finderContactSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String query = (String) obj;
        kotlin.jvm.internal.o.g(query, "query");
        FinderContactSearchUI finderContactSearchUI = this.f118525d;
        t4 t4Var = finderContactSearchUI.K;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.f118440l = query;
        FTSSearchView fTSSearchView = finderContactSearchUI.f118075r;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(query, null);
        finderContactSearchUI.I = 2;
        finderContactSearchUI.V6(query);
        return oh5.f0.f319900a;
    }
}
