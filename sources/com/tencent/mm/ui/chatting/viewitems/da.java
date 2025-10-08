package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.wm2;
import wq4.z04;

/* loaded from: classes7.dex */
public class da extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190793s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44655wq);
        ba baVar = new ba();
        baVar.a(ziVar, true);
        ziVar.setTag(baVar);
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
        ea.b(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        boolean z16 = !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        if (i8Var != null && !z16) {
            g4Var.c(iC, 111, 0, this.f190793s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            oq4.l.g("favorite");
            if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f190793s) && a0.F(i8Var.V0()) && !this.f190793s.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        wm2 wm2VarA;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (wm2VarA = ea.a(qVarU)) == null) {
            return false;
        }
        ea.c(cVar.g(), i8Var, wm2VarA);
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
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Resources.NotFoundException {
        this.f190793s = cVar;
        ba baVar = (ba) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            wm2 wm2VarA = ea.a(qVarU);
            if (wm2VarA != null && ((z04) wm2VarA.getCustom(8)) != null) {
                String string = wm2VarA.getString(0);
                TextView textView = baVar.f190641b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string));
                baVar.f190645f.setText(((z04) wm2VarA.getCustom(8)).getInteger(1) == 1 ? cVar.g().getResources().getString(R.string.m9u) : cVar.g().getResources().getString(R.string.m9v));
                baVar.f190642c.setVisibility(0);
                if (com.tencent.mm.sdk.platformtools.x8.K0(wm2VarA.getString(2))) {
                    com.tencent.mm.plugin.sns.model.l4.Na().T(baVar.f190642c, -1, R.drawable.aqs, baVar.hashCode());
                } else {
                    fj0.e eVar = fj0.e.f229621a;
                    fj0.e.f229622b.c(wm2VarA.getString(2), baVar.f190642c, ea.f190884a);
                }
                baVar.f190643d.setText(wm2VarA.getString(3));
            }
            View view = baVar.clickArea;
            if (view != null) {
                view.setOnClickListener(s(cVar));
                baVar.clickArea.setOnLongClickListener(q(cVar));
                baVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
                baVar.clickArea.setTag(new gt(i8Var, this.f190793s.B(), baVar, null));
            }
        }
        ImageView imageView = baVar.f190644e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        V(baVar, i8Var.S0() < 2, true);
        R(baVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}
