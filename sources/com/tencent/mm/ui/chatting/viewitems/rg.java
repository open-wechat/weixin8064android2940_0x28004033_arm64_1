package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class rg extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192296s;

    /* renamed from: t, reason: collision with root package name */
    public ug f192297t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44631vy);
        vg vgVar = new vg();
        vgVar.a(ziVar);
        ziVar.setTag(vgVar);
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
    public boolean K(MenuItem menuItem, final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        com.tencent.mm.ui.chatting.manager.z.a(i8Var, cVar.g(), new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.rg$$a
            @Override // java.lang.Runnable
            public final void run() {
                rg rgVar = this.f192298d;
                rgVar.getClass();
                nx4.c cVar2 = cVar;
                boolean zB = cVar2.B();
                com.tencent.mm.storage.i8 i8Var2 = i8Var;
                rn0.q qVarU = rn0.q.u(nt0.g9.l(zB, i8Var2.j(), i8Var2.J0()));
                if (qVarU != null) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16979, qVarU.f347434h2, qVarU.f347426f2, 0, 2);
                }
                x1.d(cVar2, i8Var2, rgVar.w(cVar2, i8Var2), -1, null);
            }
        });
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        wg.a(this.f192296s, g4Var, view, i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f192296s = cVar;
        vg vgVar = (vg) g0Var;
        if (this.f192297t == null) {
            this.f192297t = new ug(this.f192296s, this);
        }
        vgVar.b(this, vgVar, g0Var, cVar, i8Var, false, this.f192297t, q(cVar));
        ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).m4();
    }
}
