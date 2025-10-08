package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ya extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f193106s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44657ws);
        wa waVar = new wa();
        waVar.a(ziVar, true);
        ziVar.setTag(waVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int itemId = menuItem.getItemId();
        if (itemId == 100) {
            return true;
        }
        if (itemId != 111) {
            return false;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGameShare$ChattingItemAppMsgGameShareTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGameShare$ChattingItemAppMsgGameShareTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if (i8Var != null) {
            g4Var.c(iC, 111, 0, this.f193106s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            g4Var.c(iC, 136, 0, this.f193106s.q().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f193106s) && a0.F(i8Var.V0()) && !this.f193106s.y()) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            bb.c(qVarU, view, cVar, i8Var, new ss(this));
            ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).aa(qVarU, Long.valueOf(i8Var.P0()), 2);
        }
        ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).aa(qVarU, Long.valueOf(i8Var.P0()), 2);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        wa waVar = (wa) g0Var;
        this.f193106s = cVar;
        waVar.b(waVar, g0Var, cVar, i8Var, str, this, false);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var = qVarU == null ? null : (com.tencent.mm.pluginsdk.ui.tools.h0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.h0.class);
        if (h0Var != null) {
            bb.b(cVar, h0Var.f181205b, h0Var.f181206c);
        }
    }
}
