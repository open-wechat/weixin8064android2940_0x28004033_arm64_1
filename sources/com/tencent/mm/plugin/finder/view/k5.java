package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124476d;

    public k5(FinderCommentFooter finderCommentFooter) {
        this.f124476d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentFooter finderCommentFooter = this.f124476d;
        finderCommentFooter.getEditText().setShowSoftInputOnFocus(true);
        finderCommentFooter.getEditText().requestFocus();
        finderCommentFooter.G(true);
    }
}
