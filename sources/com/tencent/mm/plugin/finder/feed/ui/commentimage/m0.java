package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.autogen.events.FinderCommentImageResetAlphaEvent;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes2.dex */
public final class m0 implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104107a;

    public m0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104107a = finderCommentImageFlowUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        d15.x.e(this.f104107a.getWindow(), -16777216);
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        d15.x.e(this.f104107a.getWindow(), -16777216);
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        FinderCommentImageResetAlphaEvent finderCommentImageResetAlphaEvent = new FinderCommentImageResetAlphaEvent();
        finderCommentImageResetAlphaEvent.f51613g.f214567a = 0.0f;
        finderCommentImageResetAlphaEvent.e();
    }
}
