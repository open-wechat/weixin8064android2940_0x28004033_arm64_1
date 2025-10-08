package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f123915d;

    public c7(FinderCommentFooter finderCommentFooter) {
        this.f123915d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentFooter finderCommentFooter = this.f123915d;
        if (finderCommentFooter.getSwitchSceneTip().getHeight() > 0) {
            finderCommentFooter.setSwitchSceneTipHeight(finderCommentFooter.getSwitchSceneTip().getHeight());
        }
        finderCommentFooter.h();
    }
}
