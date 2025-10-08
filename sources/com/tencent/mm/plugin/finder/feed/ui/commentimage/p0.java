package com.tencent.mm.plugin.finder.feed.ui.commentimage;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104126d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(0);
        this.f104126d = finderCommentImageFlowUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104126d;
        finderCommentImageFlowUI.finish();
        finderCommentImageFlowUI.overridePendingTransition(0, 0);
        return oh5.f0.f319900a;
    }
}
