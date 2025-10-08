package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.ui.tools.z3;

/* loaded from: classes2.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104125d;

    public p(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104125d = finderCommentImageFlowUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z3 z3Var = this.f104125d.f104028v;
        if (z3Var != null) {
            z3Var.d();
        }
    }
}
