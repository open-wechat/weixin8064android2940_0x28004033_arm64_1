package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(FinderFeedSearchUI finderFeedSearchUI) {
        super(1);
        this.f118534d = finderFeedSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        String suggestion = (String) obj;
        kotlin.jvm.internal.o.g(suggestion, "suggestion");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "onSuggestion Click :".concat(suggestion), null);
        FinderFeedSearchUI finderFeedSearchUI = this.f118534d;
        FTSSearchView fTSSearchView = finderFeedSearchUI.f118099q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().p(suggestion, null, true);
        j4 j4Var = finderFeedSearchUI.S;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(suggestion);
        finderFeedSearchUI.E = 4;
        finderFeedSearchUI.H = 0;
        finderFeedSearchUI.i7();
        finderFeedSearchUI.V = null;
        FinderFeedSearchUI.l7(finderFeedSearchUI, suggestion, null, false, false, 14, null);
        return oh5.f0.f319900a;
    }
}
