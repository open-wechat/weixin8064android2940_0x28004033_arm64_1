package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.coroutines.Continuation;
import y45.b4;
import y45.c4;

/* loaded from: classes2.dex */
public final class u implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104144d;

    public u(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104144d = finderCommentImageFlowUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        oh5.l lVar = (oh5.l) obj;
        sf2.y0 y0Var = (sf2.y0) lVar.f319907d;
        int iIntValue = ((Number) lVar.f319908e).intValue();
        int iF0 = y0Var.f355659d.F0();
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104144d;
        if (iF0 == 2) {
            int i16 = FinderCommentImageFlowUI.R;
            finderCommentImageFlowUI.U6().f104061n.add(iIntValue, y0Var);
            WxRecyclerAdapter wxRecyclerAdapter = finderCommentImageFlowUI.f104027u;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemInserted(iIntValue);
            }
        }
        int i17 = c4.f429800t;
        b4 b4Var = new b4(finderCommentImageFlowUI);
        b4Var.f429784e = finderCommentImageFlowUI.getString(R.string.lot);
        b4Var.c(R.raw.check_mark_regular);
        b4Var.a(finderCommentImageFlowUI.getString(R.string.nef));
        b4Var.f429780a.f429976b = new t(finderCommentImageFlowUI, y0Var);
        b4Var.e();
        return oh5.f0.f319900a;
    }
}
