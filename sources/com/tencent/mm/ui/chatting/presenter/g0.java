package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.ui.chatting.gallery.FinderFeedHistoryListUI;

/* loaded from: classes7.dex */
public final class g0 implements m50.j {

    /* renamed from: d, reason: collision with root package name */
    public String f189910d = "";

    /* renamed from: e, reason: collision with root package name */
    public final e4 f189911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f189912f;

    public g0(k0 k0Var) {
        this.f189912f = k0Var;
        this.f189911e = new e4(rg0.j1.e().a(), (d4) new f0(k0Var, this), false);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHistoryListPresenter", "onSearchEditTextReady", null);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String searchText) {
        kotlin.jvm.internal.o.g(searchText, "searchText");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHistoryListPresenter", "onSearchChange query=" + this.f189910d + " searchText=" + searchText, null);
        if (kotlin.jvm.internal.o.b(this.f189910d, searchText)) {
            return;
        }
        this.f189910d = searchText;
        e4 e4Var = this.f189911e;
        e4Var.d();
        e4Var.c(500L, 500L);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHistoryListPresenter", "onQuitSearch", null);
        ox4.b bVar = this.f189912f.f189946h;
        if (bVar != null) {
            FinderFeedHistoryListUI finderFeedHistoryListUI = (FinderFeedHistoryListUI) bVar;
            finderFeedHistoryListUI.finish();
            finderFeedHistoryListUI.overridePendingTransition(0, 0);
        }
    }

    @Override // m50.j
    public void g6() {
    }

    @Override // m50.j
    public void h2(boolean z16, String[] strArr, long j16, int i16) {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }

    @Override // m50.j
    public void y2() {
    }
}
