package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ro extends ip {

    /* renamed from: x, reason: collision with root package name */
    public nx4.c f192312x;

    @Override // com.tencent.mm.ui.chatting.viewitems.ip, com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44638w5);
        to toVar = new to();
        toVar.a(ziVar, true);
        ziVar.setTag(toVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.ip, com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (!i8Var.x2()) {
            return true;
        }
        int iC = ((gt) view.getTag()).c();
        if (i8Var.S0() == 5) {
            g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
        }
        if (this.f192312x.D()) {
            return true;
        }
        g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f192312x = cVar;
        to toVar = (to) g0Var;
        gu0.a aVarA = gu0.a.a(i8Var.j());
        if (aVarA == null) {
            return;
        }
        String str2 = aVarA.f256094a;
        l(toVar, cVar, i8Var, str2);
        k(toVar, cVar, str2, i8Var);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).lb(toVar.f192740b.getContext(), gu0.b.a(aVarA), (int) toVar.f192740b.getTextSize(), 1, null, "");
        toVar.f192740b.setTag(new gt(i8Var, cVar.B(), toVar, null));
        toVar.f192740b.setOnLongClickListener(q(cVar));
    }
}
