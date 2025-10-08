package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124558d;

    public l6(FinderCommentFooter finderCommentFooter) {
        this.f124558d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentFooter finderCommentFooter = this.f124558d;
        finderCommentFooter.p(finderCommentFooter.getEditText().getText());
    }
}
