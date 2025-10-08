package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.plugin.finder.view.FinderCommentFooter;

/* loaded from: classes2.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f104091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f104093f;

    public j0(FinderCommentFooter finderCommentFooter, FinderCommentImageFlowUI finderCommentImageFlowUI, sf2.y0 y0Var) {
        this.f104091d = finderCommentFooter;
        this.f104092e = finderCommentImageFlowUI;
        this.f104093f = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderCommentImageFlowUI.R;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104092e;
        this.f104091d.l(finderCommentImageFlowUI.U6().f104056f, this.f104093f.f355659d, finderCommentImageFlowUI.U6().f104056f == 2);
    }
}
