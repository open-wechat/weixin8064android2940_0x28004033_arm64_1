package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class sg extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192395s;

    /* renamed from: t, reason: collision with root package name */
    public ug f192396t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44684xh);
        vg vgVar = new vg();
        vgVar.a(ziVar);
        ziVar.setTag(vgVar);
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
        if (menuItem.getItemId() == 111) {
            rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
            if (qVarU != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16979, qVarU.f347434h2, qVarU.f347426f2, 0, 2);
            }
            x1.d(cVar, i8Var, w(cVar, i8Var), -1, null);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        wg.a(this.f192395s, g4Var, view, i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return true;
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
        this.f192395s = cVar;
        vg vgVar = (vg) g0Var;
        if (this.f192396t == null) {
            this.f192396t = new ug(this.f192395s, this);
        }
        vgVar.b(this, vgVar, g0Var, cVar, i8Var, true, this.f192396t, q(cVar));
        R(vgVar, i8Var, cVar.r(), cVar.B(), cVar, this);
        ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).m4();
    }
}
