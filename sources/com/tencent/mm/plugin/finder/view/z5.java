package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125415d;

    public z5(FinderCommentFooter finderCommentFooter) {
        this.f125415d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f125415d.setFrozen(false);
    }
}
