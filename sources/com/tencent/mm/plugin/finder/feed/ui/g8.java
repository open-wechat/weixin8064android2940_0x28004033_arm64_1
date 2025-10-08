package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class g8 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveBizListUI f104321a;

    public g8(FinderLiveBizListUI finderLiveBizListUI) {
        this.f104321a = finderLiveBizListUI;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        FinderLiveBizListUI finderLiveBizListUI = this.f104321a;
        f8 f8Var = new f8(finderLiveBizListUI);
        int i16 = FinderLiveBizListUI.f103538z;
        finderLiveBizListUI.U6(f8Var);
        return true;
    }
}
