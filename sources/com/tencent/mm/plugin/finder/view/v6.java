package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125163d;

    public v6(FinderCommentFooter finderCommentFooter) {
        this.f125163d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderCommentFooter finderCommentFooter = this.f125163d;
        if (finderCommentFooter.getFooterMode() != 2) {
            FinderCommentFooter.e(finderCommentFooter, false);
        }
    }
}
