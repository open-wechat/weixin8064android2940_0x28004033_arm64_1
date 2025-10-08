package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class gk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f121620d;

    /* renamed from: e */
    public final /* synthetic */ lk f121621e;

    public gk(c75.s0 s0Var, lk lkVar) {
        this.f121620d = s0Var;
        this.f121621e = lkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/SettingItemConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f121620d;
        o32.g gVar = (o32.g) s0Var.f20435i;
        if (!gVar.i().isEmpty()) {
            lk lkVar = this.f121621e;
            lkVar.getClass();
            List listI = gVar.i();
            List listQ0 = ph5.n0.Q0(ph5.c0.g(listI));
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(s0Var.f20431e, 1, true);
            i1Var.q(gVar.f316324d, 17, 0);
            i1Var.f198461i = new jk(listI, listQ0);
            i1Var.f198469q = new kk(lkVar, gVar, s0Var);
            i1Var.u();
        } else {
            gVar.k(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/SettingItemConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
