package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;

/* loaded from: classes7.dex */
public class f8 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191012s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44603v2);
        e8 e8Var = new e8();
        e8Var.a(ziVar, false);
        ziVar.setTag(e8Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        h8.a(cVar.g(), i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (nt0.s9.z(i8Var) || nt0.s9.w(i8Var)) {
            return true;
        }
        g4Var.c(0, 111, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        h8.b(cVar, i8Var);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f191012s = cVar;
        e8 e8Var = (e8) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            pp2.h hVar = (pp2.h) qVarU.x(pp2.h.class);
            if (hVar != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                dVarA.c(new oe2.z3(hVar.f329464d, f40.f119622f), e8Var.f190875b, p1Var.h(oe2.o1.f319034p));
                TextView textView = e8Var.f190876c;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String str2 = hVar.f329465e;
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, str2));
                int i16 = hVar.f329467g;
                if (i16 > 0) {
                    e8Var.f190877d.setVisibility(0);
                    if (i16 != 1) {
                        if (i16 == 2) {
                            e8Var.f190877d.setImageResource(R.raw.icons_filled_star_identify_enterprise);
                        } else if (i16 == 100) {
                            e8Var.f190877d.setVisibility(8);
                        }
                    } else if (hVar.f329468h.isEmpty()) {
                        e8Var.f190877d.setImageDrawable(com.tencent.mm.ui.gk.e(cVar.g(), R.raw.icons_filled_star_identify, cVar.q().getColor(R.color.f35367a7)));
                    } else {
                        fj0.d dVarE = p1Var.e();
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        dVarE.c(new oe2.z3(hVar.f329468h, f40.f119621e), e8Var.f190877d, p1Var.h(oe2.o1.C));
                    }
                } else {
                    e8Var.f190877d.setVisibility(8);
                }
                if (i16 != 1 || com.tencent.mm.sdk.platformtools.x8.K0(hVar.f329466f)) {
                    e8Var.f190878e.setVisibility(8);
                } else {
                    e8Var.f190878e.setVisibility(0);
                    e8Var.f190878e.setText(hVar.f329466f);
                }
            }
            e8Var.clickArea.setOnClickListener(s(cVar));
            e8Var.clickArea.setOnLongClickListener(q(cVar));
            e8Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            e8Var.clickArea.setTag(new gt(i8Var, this.f191012s.B(), e8Var, null));
        }
    }
}
