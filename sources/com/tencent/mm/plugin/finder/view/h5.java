package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class h5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124301d;

    public h5(FinderCommentFooter finderCommentFooter) {
        this.f124301d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderCommentFooter finderCommentFooter = this.f124301d;
        String lastFromName = finderCommentFooter.getLastFromName();
        FinderCommentFooter finderCommentFooter2 = this.f124301d;
        FinderCommentFooter.k(finderCommentFooter, lastFromName, finderCommentFooter2.getLastActionStrID(), finderCommentFooter2.getLastToName(), finderCommentFooter2.getLastTag(), false, false, false, false, 224, null);
    }
}
