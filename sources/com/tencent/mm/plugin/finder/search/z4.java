package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes2.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicSearchUI f118553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(FinderTopicSearchUI finderTopicSearchUI) {
        super(1);
        this.f118553d = finderTopicSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderTopicSearchUI finderTopicSearchUI = this.f118553d;
        FTSSearchView fTSSearchView = finderTopicSearchUI.f118152e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().n(it, null);
        finderTopicSearchUI.O6(it);
        return oh5.f0.f319900a;
    }
}
