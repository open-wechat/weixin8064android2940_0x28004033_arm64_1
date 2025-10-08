package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f103995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(FinderGallerySearchUI finderGallerySearchUI) {
        super(1);
        this.f103995d = finderGallerySearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String suggestion = (String) obj;
        kotlin.jvm.internal.o.g(suggestion, "suggestion");
        FinderGallerySearchUI finderGallerySearchUI = this.f103995d;
        com.tencent.mm.sdk.platformtools.m2.j(finderGallerySearchUI.f103441q, "onSuggestion Click :".concat(suggestion), null);
        FTSSearchView fTSSearchView = finderGallerySearchUI.f103443s;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(suggestion, null);
        com.tencent.mm.plugin.finder.search.j4 j4Var = finderGallerySearchUI.F;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(suggestion);
        finderGallerySearchUI.f103450z = 4;
        FinderGallerySearchUI.V6(finderGallerySearchUI, suggestion, null, 2, null);
        return oh5.f0.f319900a;
    }
}
