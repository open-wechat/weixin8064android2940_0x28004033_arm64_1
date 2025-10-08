package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class t4 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192626s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) throws Resources.NotFoundException {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44641wa);
        p4 p4Var = new p4();
        p4Var.a(ziVar, false);
        ziVar.setTag(p4Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 103) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            return true;
        }
        tw4.e1.z(cVar.g(), cVar.q().getString(R.string.b5h), cVar.q().getString(R.string.f46511xy), cVar.q().getString(R.string.b5i), cVar.q().getString(R.string.f46319sg), new r4(this, i8Var.V0(), qVarU.f347437i1, qVarU.f347441j1, qVarU.f347445k1, qVarU.f347449l1, qVarU.f347429g1, qVarU.f347457n1, qVarU.f347461o1, cVar), new s4(this));
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, this.f192626s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CHoneyPayTo", "click honey pay", null);
            String queryParameter = Uri.parse(((rn0.b) qVarU.x(rn0.b.class)).f347190b).getQueryParameter("cardNo");
            Intent intent = new Intent();
            intent.putExtra("key_is_payer", true);
            intent.putExtra("key_card_no", queryParameter);
            oq4.l.j(cVar.g(), "honey_pay", ".ui.HoneyPayProxyUI", intent, null);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Throwable {
        this.f192626s = cVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        p4 p4Var = (p4) g0Var;
        if (qVarU != null) {
            rn0.b bVar = (rn0.b) qVarU.x(rn0.b.class);
            u4.a(p4Var, qVarU, true);
            u4.b(cVar, i8Var, bVar, p4Var, qVarU);
            u4.c(cVar, i8Var, bVar, p4Var, qVarU);
            u4.d(cVar, i8Var, bVar, p4Var, qVarU);
            u4.e(cVar, i8Var, bVar, p4Var, qVarU);
            u4.f(cVar, i8Var, bVar, p4Var, qVarU);
        }
        p4Var.clickArea.setOnClickListener(s(cVar));
        p4Var.clickArea.setOnLongClickListener(q(cVar));
        p4Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        p4Var.clickArea.setTag(new gt(i8Var, this.f192626s.B(), g0Var, null));
    }
}
