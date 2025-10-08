package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f125120d;

    public u6(FinderCommentFooter finderCommentFooter) {
        this.f125120d = finderCommentFooter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentFooter finderCommentFooter = this.f125120d;
        if (finderCommentFooter.getSwitchSceneTip().getHeight() > 0) {
            finderCommentFooter.setSwitchSceneTipHeight(finderCommentFooter.getSwitchSceneTip().getHeight());
        }
        finderCommentFooter.h();
    }
}
