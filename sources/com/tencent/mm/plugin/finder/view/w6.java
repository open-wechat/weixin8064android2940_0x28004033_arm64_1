package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125246d;

    public w6(FinderCommentFooter finderCommentFooter) {
        this.f125246d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderCommentFooter finderCommentFooter = this.f125246d;
        finderCommentFooter.setFrozen(false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentFooter", "onSelectImage footerMode " + finderCommentFooter.getFooterMode(), null);
        if (finderCommentFooter.getFooterMode() == 1) {
            FinderCommentFooter.e(finderCommentFooter, false);
        } else {
            finderCommentFooter.G(true);
        }
    }
}
