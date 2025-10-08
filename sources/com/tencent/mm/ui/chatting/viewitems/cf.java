package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class cf extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190719s;

    public static boolean Z(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || qVarU.f347435i != 60) {
            return false;
        }
        try {
            ((o40.i) bv4.n0.c(o40.i.class)).getClass();
            ((o40.i) bv4.n0.c(o40.i.class)).getClass();
            if (!gp.b.g(cVar.g()) && !gp.b.C(cVar.g()) && !gp.b.v(cVar.g()) && !gp.b.e(cVar.g())) {
                xi0.o oVar = (xi0.o) qVarU.x(xi0.o.class);
                long j16 = Long.parseLong(oVar.f423964b);
                String str2 = oVar.f423965c;
                String str3 = oVar.f423966d;
                ph0.g gVar = new ph0.g();
                gVar.f327125a = 0;
                gVar.f327129e = str3;
                gVar.f327126b = cVar.v();
                gVar.f327127c = j16;
                gVar.f327128d = str2;
                gVar.f327130f = str;
                gVar.a();
                if (str == null) {
                    str = cVar.s().h1();
                }
                ux1.o.f376765h = str;
                nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                long j17 = (int) cVar.s().f61774x2;
                ((mz.m) rVar).getClass();
                ux1.o.f376766i = fx1.b.s(j17);
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgShareLiveTo", "jump to live fail: %s", e16.getMessage());
            return true;
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        zi ziVar = new zi(layoutInflater, R.layout.f44678xb);
        ziVar.setTag(new df(ziVar, Boolean.TRUE));
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f190719s) && a0.F(i8Var.V0()) && !this.f190719s.y()) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return Z(view, cVar, i8Var, w(cVar, i8Var));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        this.f190719s = cVar;
        if (g0Var instanceof df) {
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (qVarU != null) {
                MMNeat7extView mMNeat7extView = ((df) g0Var).f190808b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                String strM = qVarU.m();
                ((w90.e) xVar).getClass();
                mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strM));
                long j16 = Long.parseLong(((xi0.o) qVarU.x(xi0.o.class)).f423964b);
                String strV = cVar.v();
                ((n40.k) ((o40.i) bv4.n0.c(o40.i.class))).fa(j16, strV, new bf(this, j16, g0Var, cVar));
            }
            g0Var.clickArea.setTag(new gt(i8Var, cVar.B(), g0Var, null));
            g0Var.clickArea.setOnClickListener(s(cVar));
            g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            g0Var.clickArea.setOnLongClickListener(q(cVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgShareLiveTo", "filling", null);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return false;
    }
}
