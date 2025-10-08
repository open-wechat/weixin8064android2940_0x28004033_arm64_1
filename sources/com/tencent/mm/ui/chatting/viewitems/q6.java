package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.po0;
import wq4.wm2;

/* loaded from: classes7.dex */
public class q6 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192150s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44655wq);
        o6 o6Var = new o6();
        o6Var.a(ziVar, true);
        ziVar.setTag(o6Var);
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
        r6.b(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            if (!nt0.s9.z(i8Var) && !nt0.s9.w(i8Var)) {
                g4Var.c(iC, 111, 0, this.f192150s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f192150s) && a0.F(i8Var.V0()) && !this.f192150s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        wm2 wm2VarA;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (wm2VarA = r6.a(qVarU)) == null) {
            return false;
        }
        r6.c(cVar.g(), i8Var, wm2VarA);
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
        String string;
        this.f192150s = cVar;
        o6 o6Var = (o6) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            wm2 wm2VarA = r6.a(qVarU);
            if (wm2VarA != null && ((po0) wm2VarA.getCustom(6)) != null) {
                if (wm2VarA.getInteger(1) == 7) {
                    string = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ta((po0) wm2VarA.getCustom(6));
                    String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getText(R.string.cmu).toString();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(((po0) wm2VarA.getCustom(6)).getString(5))) {
                        string2 = ((po0) wm2VarA.getCustom(6)).getString(5);
                    }
                    o6Var.f191975f.setText(string2);
                } else {
                    string = wm2VarA.getString(0);
                }
                TextView textView = o6Var.f191971b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string));
                if (com.tencent.mm.sdk.platformtools.x8.K0(wm2VarA.getString(2))) {
                    o6Var.f191972c.setVisibility(4);
                } else {
                    o6Var.f191972c.setVisibility(0);
                    fj0.e eVar = fj0.e.f229621a;
                    fj0.e.f229622b.c(wm2VarA.getString(2), o6Var.f191972c, r6.f192233a);
                }
                o6Var.f191973d.setText(wm2VarA.getString(3));
            }
            View view = o6Var.clickArea;
            if (view != null) {
                view.setOnClickListener(s(cVar));
                o6Var.clickArea.setOnLongClickListener(q(cVar));
                o6Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
                o6Var.clickArea.setTag(new gt(i8Var, this.f192150s.B(), o6Var, null));
            }
        }
        ImageView imageView = o6Var.f191974e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(o6Var, i8Var.S0() < 2, true);
        R(o6Var, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
