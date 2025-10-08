package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.MMNeat7extView;
import wq4.s12;

/* loaded from: classes7.dex */
public class o7 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191976s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        zi ziVar = new zi(layoutInflater, R.layout.f44650wk);
        ziVar.setTag(new p7(ziVar, Boolean.TRUE));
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
        if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191976s) && a0.F(i8Var.V0()) && !this.f191976s.y()) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        s12 s12Var;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || qVarU.f347435i != 65) {
            return false;
        }
        try {
            pp2.b bVar = (pp2.b) qVarU.x(pp2.b.class);
            if (bVar != null && (s12Var = bVar.f329409b) != null) {
                long jY = ah0.v.Y(s12Var.getString(2));
                long jY2 = ah0.v.Y(s12Var.getString(0));
                try {
                    String strW = w(cVar, i8Var);
                    if (strW == null) {
                        strW = cVar.s().h1();
                    }
                    ux1.o.f376765h = strW;
                    nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                    long j16 = (int) cVar.s().f61774x2;
                    ((mz.m) rVar).getClass();
                    ux1.o.f376766i = fx1.b.s(j16);
                    new Intent().putExtra("KEY_PARAMS_SOURCE_TYPE", s12Var.getInteger(15));
                    ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ta(null, com.tencent.mm.sdk.platformtools.a3.f181960a, jY, Long.valueOf(jY2), s12Var.getString(12), s12Var.getString(4), "", "", "");
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgLiveInviteTo", "jump to live fail: %s", e.getMessage());
                    return true;
                }
            }
            return true;
        } catch (Exception e17) {
            e = e17;
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        pp2.b bVar;
        this.f191976s = cVar;
        if (g0Var instanceof p7) {
            p7 p7Var = (p7) g0Var;
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (qVarU != null && (bVar = (pp2.b) qVarU.x(pp2.b.class)) != null) {
                s12 s12Var = bVar.f329409b;
                MMNeat7extView mMNeat7extView = p7Var.f192046b;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = cVar.g();
                String string = s12Var.getString(3);
                ((w90.e) xVar).getClass();
                mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, string));
                if (s12Var.getString(5) != null) {
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    fj0.d dVarE = p1Var.e();
                    v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
                    String string2 = s12Var.getString(5);
                    if (string2 == null) {
                        string2 = "";
                    }
                    dVarE.c(((dz0.p7) d5Var).aa(string2, f40.f119622f), p7Var.f192047c, p1Var.h(oe2.o1.f319035q));
                }
            }
            g0Var.clickArea.setTag(new gt(i8Var, cVar.B(), g0Var, null));
            g0Var.clickArea.setOnClickListener(s(cVar));
            g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            g0Var.clickArea.setOnLongClickListener(q(cVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgLiveInviteTo", "filling", null);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean y() {
        return false;
    }
}
