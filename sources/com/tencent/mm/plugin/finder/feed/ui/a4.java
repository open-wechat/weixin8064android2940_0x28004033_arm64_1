package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f103922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(FinderGallerySearchUI finderGallerySearchUI) {
        super(1);
        this.f103922d = finderGallerySearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderGallerySearchUI finderGallerySearchUI = this.f103922d;
        com.tencent.mm.plugin.finder.search.t4 t4Var = finderGallerySearchUI.G;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.f118440l = it;
        FTSSearchView fTSSearchView = finderGallerySearchUI.f103443s;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(it, null);
        finderGallerySearchUI.f103450z = 2;
        FinderGallerySearchUI.V6(finderGallerySearchUI, it, null, 2, null);
        return oh5.f0.f319900a;
    }
}
