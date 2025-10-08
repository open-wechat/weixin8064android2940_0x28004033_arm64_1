package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class t implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104139a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f104140b;

    public t(FinderCommentImageFlowUI finderCommentImageFlowUI, sf2.y0 y0Var) {
        this.f104139a = finderCommentImageFlowUI;
        this.f104140b = y0Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() {
        sf2.y0 y0Var = this.f104140b;
        Long lValueOf = Long.valueOf(y0Var.getItemId());
        Long lValueOf2 = Long.valueOf(y0Var.f355659d.d1());
        int i16 = FinderCommentImageFlowUI.R;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104139a;
        finderCommentImageFlowUI.getClass();
        if (lValueOf != null && lValueOf2 != null) {
            Intent intent = finderCommentImageFlowUI.B;
            intent.putExtra("lastSentCommentIdKey", lValueOf.longValue());
            intent.putExtra("lastSentCommentRootIdKey", lValueOf2.longValue());
        }
        finderCommentImageFlowUI.V6();
    }
}
