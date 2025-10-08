package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes3.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z7 f108065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(z7 z7Var) {
        super(1);
        this.f108065d = z7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z7 z7Var = this.f108065d;
        if (((zd2.d4) z7Var.P0(zd2.d4.class)).p4()) {
            if (z7Var.f109232y == null) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(z7Var.f3734d.getContext(), 1, true);
                z7Var.f109232y = i1Var;
                i1Var.L1 = true;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = z7Var.f109232y;
            if (i1Var2 != null) {
                i1Var2.U1 = false;
            }
            if (i1Var2 != null) {
                i1Var2.f198461i = new s7(z7Var);
            }
            if (i1Var2 != null) {
                i1Var2.f198469q = new t7(z7Var);
            }
            if (i1Var2 != null) {
                i1Var2.p(new u7(z7Var));
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var3 = z7Var.f109232y;
            if (i1Var3 != null) {
                i1Var3.u();
            }
        }
        return oh5.f0.f319900a;
    }
}
