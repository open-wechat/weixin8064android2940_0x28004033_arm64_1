package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(0);
        this.f104046d = finderCommentImageFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderCommentImageFlowUI.R;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104046d;
        finderCommentImageFlowUI.U6().f104056f = finderCommentImageFlowUI.U6().f104056f == 2 ? 1 : 2;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20.f118939a.t1(finderCommentImageFlowUI.U6().f104056f);
        return oh5.f0.f319900a;
    }
}
