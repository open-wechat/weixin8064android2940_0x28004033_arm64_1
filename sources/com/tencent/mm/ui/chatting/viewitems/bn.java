package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public class bn extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44586ui);
        cq cqVar = new cq();
        cqVar.a(ziVar, false);
        ziVar.setTag(cqVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        ((iq) view.getTag()).c();
        g4Var.clear();
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        cq cqVar = (cq) g0Var;
        cqVar.f190748b.setTag(R.id.bon, Long.valueOf(i8Var.getMsgId()));
        cqVar.f190748b.setTag(R.id.rfh, i8Var.V0());
        cqVar.f190748b.setTag(R.id.bom, Boolean.TRUE);
        cqVar.f190748b.setMaxLines(Integer.MAX_VALUE);
        cqVar.f190748b.setTag(new iq(i8Var, cVar.B(), cqVar, null));
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        Objects.requireNonNull(qVarU);
        Map map = qVarU.D2;
        V(cqVar, i8Var.S0() < 2, true);
        dn.a(cVar, cqVar, map, i8Var);
        l(cqVar, cVar, i8Var, str);
        k(cqVar, cVar, str, i8Var);
        cqVar.f190748b.setOnLongClickListener(q(cVar));
        MMNeat7extView mMNeat7extView = cqVar.f190748b;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(cqVar.f190748b.getContext())));
    }
}
