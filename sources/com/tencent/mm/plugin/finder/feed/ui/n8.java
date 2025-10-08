package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes9.dex */
public final class n8 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveBizSearchUI f104559a;

    public n8(FinderLiveBizSearchUI finderLiveBizSearchUI) {
        this.f104559a = finderLiveBizSearchUI;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        FinderLiveBizSearchUI finderLiveBizSearchUI = this.f104559a;
        FTSSearchView fTSSearchView = finderLiveBizSearchUI.f103550u;
        if (fTSSearchView != null) {
            finderLiveBizSearchUI.U6(wk5.n0.q0(fTSSearchView.getFtsEditText().getEditText().getText().toString()).toString(), new p8(finderLiveBizSearchUI));
            return true;
        }
        kotlin.jvm.internal.o.o("searchView");
        throw null;
    }
}
