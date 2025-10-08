package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class i5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentFooter f124336d;

    public i5(FinderCommentFooter finderCommentFooter) {
        this.f124336d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentFooter finderCommentFooter = this.f124336d;
        finderCommentFooter.setFrozen(false);
        finderCommentFooter.G(true);
    }
}
