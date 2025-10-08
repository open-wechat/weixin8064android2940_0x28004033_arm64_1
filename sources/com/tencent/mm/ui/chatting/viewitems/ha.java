package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.wm2;

/* loaded from: classes7.dex */
public class ha extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191381s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44655wq);
        fa faVar = new fa();
        faVar.a(ziVar, true);
        ziVar.setTag(faVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        ia.a(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f191381s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191381s) && a0.F(i8Var.V0()) && !this.f191381s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        wm2 wm2VarC;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (wm2VarC = ia.c(qVarU)) == null) {
            return false;
        }
        ia.b(cVar.g(), i8Var, wm2VarC);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191381s = cVar;
        fa faVar = (fa) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            wm2 wm2VarC = ia.c(qVarU);
            if (wm2VarC != null) {
                String string = wm2VarC.getInteger(1) == 1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f8m, wm2VarC.getString(0)) : wm2VarC.getString(0);
                TextView textView = faVar.f191015b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string));
                fj0.e eVar = fj0.e.f229621a;
                fj0.e.f229622b.c(wm2VarC.getString(2), faVar.f191016c, ia.f191479a);
                faVar.f191017d.setText(wm2VarC.getString(3));
            }
            View view = faVar.clickArea;
            if (view != null) {
                view.setOnClickListener(s(cVar));
                faVar.clickArea.setOnLongClickListener(q(cVar));
                faVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
                faVar.clickArea.setTag(new gt(i8Var, this.f191381s.B(), faVar, null));
            }
        }
        ImageView imageView = faVar.f191018e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(faVar, i8Var.S0() < 2, true);
        R(faVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
