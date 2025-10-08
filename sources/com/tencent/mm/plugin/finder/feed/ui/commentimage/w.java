package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104149d;

    public w(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104149d = finderCommentImageFlowUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (((Number) obj).intValue() == -4012) {
            int i16 = c4.f198366n;
            FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104149d;
            b4 b4Var = new b4(finderCommentImageFlowUI);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.f198353c = finderCommentImageFlowUI.getString(R.string.nfa);
            b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
