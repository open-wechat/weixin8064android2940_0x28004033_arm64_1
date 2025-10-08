package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class so extends pp {

    /* renamed from: x, reason: collision with root package name */
    public nx4.c f192428x;

    @Override // com.tencent.mm.ui.chatting.viewitems.pp, com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (!i8Var.x2()) {
            return true;
        }
        int iC = ((gt) view.getTag()).c();
        if (i8Var.S0() == 5) {
            g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
        }
        if (this.f192428x.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f192428x = cVar;
        cq cqVar = (cq) g0Var;
        gu0.a aVarA = gu0.a.a(i8Var.j());
        V(cqVar, i8Var.S0() < 2, true);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).lb(cqVar.f190748b.getContext(), gu0.b.a(aVarA), (int) cqVar.f190748b.getTextSize(), 1, null, "");
        cqVar.f190748b.setTag(new gt(i8Var, cVar.B(), cqVar, null));
        cqVar.f190748b.setOnLongClickListener(q(cVar));
        R(cqVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
