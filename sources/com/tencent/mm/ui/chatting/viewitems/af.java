package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class af extends a0 {
    public static boolean Z(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String strH1 = str;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || qVarU.f347435i != 60) {
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.i9.SessionGroupLive.k(view.getContext(), null)) {
            return true;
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
                gVar.f327125a = 1;
                gVar.f327129e = str3;
                gVar.f327126b = cVar.v();
                gVar.f327127c = j16;
                gVar.f327128d = str2;
                gVar.f327132h = 2;
                gVar.f327130f = strH1;
                gVar.a();
                if (strH1 == null) {
                    strH1 = cVar.s().h1();
                }
                ux1.o.f376765h = strH1;
                nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                long j17 = (int) cVar.s().f61774x2;
                ((mz.m) rVar).getClass();
                ux1.o.f376766i = fx1.b.s(j17);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveVisitorIDKeyStat", "markVisitorClickSysMsgEnterLive", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1381L, 0L, 1L);
                ((n40.k) ((o40.i) bv4.n0.c(o40.i.class))).fa(j16, cVar.v(), new ze(cVar));
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgShareLiveFrom", "jump to live fail: %s", e16.getMessage());
            return false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        zi ziVar = new zi(layoutInflater, R.layout.f44625vs);
        ziVar.setTag(new df(ziVar, Boolean.TRUE));
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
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
        ((gt) view.getTag()).c();
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return Z(view, cVar, i8Var, w(cVar, i8Var));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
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
                ((n40.k) ((o40.i) bv4.n0.c(o40.i.class))).fa(j16, strV, new ye(this, j16, g0Var, cVar, strV));
            }
            g0Var.clickArea.setTag(new gt(i8Var, cVar.B(), g0Var, null));
            g0Var.clickArea.setOnClickListener(s(cVar));
            g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            g0Var.clickArea.setOnLongClickListener(q(cVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgShareLiveFrom", "filling", null);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return false;
    }
}
