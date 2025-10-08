package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes9.dex */
public final class ha implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104357a;

    public ha(FinderLiveHistoryUI finderLiveHistoryUI) {
        this.f104357a = finderLiveHistoryUI;
    }

    @Override // k75.c
    public void a(boolean z16) {
        int i16 = FinderLiveHistoryUI.f103581z;
        FinderLiveHistoryUI finderLiveHistoryUI = this.f104357a;
        finderLiveHistoryUI.getClass();
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new la(finderLiveHistoryUI, null), 3, null);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        int i16 = FinderLiveHistoryUI.f103581z;
        FinderLiveHistoryUI finderLiveHistoryUI = this.f104357a;
        finderLiveHistoryUI.getClass();
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new fa(finderLiveHistoryUI, null), 3, null);
        return true;
    }
}
