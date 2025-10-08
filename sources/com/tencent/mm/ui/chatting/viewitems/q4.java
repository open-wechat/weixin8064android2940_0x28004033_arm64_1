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
public class q4 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192148s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) throws Resources.NotFoundException {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44591up);
        p4 p4Var = new p4();
        p4Var.a(ziVar, false);
        ziVar.setTag(p4Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return menuItem.getItemId() == 100;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, this.f192148s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgC2CHoneyPayFrom", "click honey pay", null);
            String queryParameter = Uri.parse(((rn0.b) qVarU.x(rn0.b.class)).f347191c).getQueryParameter("cardNo");
            Intent intent = new Intent();
            intent.putExtra("key_is_payer", false);
            intent.putExtra("key_card_no", queryParameter);
            if (!com.tencent.mm.sdk.platformtools.i9.SessionPayment.k(view.getContext(), null)) {
                return true;
            }
            oq4.l.j(cVar.g(), "honey_pay", ".ui.HoneyPayProxyUI", intent, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 0, 1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Throwable {
        this.f192148s = cVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        p4 p4Var = (p4) g0Var;
        if (qVarU != null) {
            rn0.b bVar = (rn0.b) qVarU.x(rn0.b.class);
            u4.a(p4Var, qVarU, false);
            u4.b(cVar, i8Var, bVar, p4Var, qVarU);
            u4.c(cVar, i8Var, bVar, p4Var, qVarU);
            u4.d(cVar, i8Var, bVar, p4Var, qVarU);
            u4.e(cVar, i8Var, bVar, p4Var, qVarU);
            u4.f(cVar, i8Var, bVar, p4Var, qVarU);
        }
        p4Var.clickArea.setOnClickListener(s(cVar));
        p4Var.clickArea.setOnLongClickListener(q(cVar));
        p4Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        p4Var.clickArea.setTag(new gt(i8Var, this.f192148s.B(), g0Var, null));
    }
}
