package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import wq4.iy0;

/* loaded from: classes2.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f116596e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(lb lbVar, b32.s1 s1Var) {
        super(1);
        this.f116595d = lbVar;
        this.f116596e = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        iy0 iy0Var;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        lb lbVar = this.f116595d;
        if (lbVar.H1 == null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) lbVar.getContext(), 1, true);
            j2 j2Var = (j2) n2.f117144s.get(lbVar.getUsername());
            if (j2Var != null && (iy0Var = j2Var.B) != null) {
                long j16 = iy0Var.f401975g;
                if (j16 > 0) {
                    i1Var.q(lbVar.getResources().getString(R.string.ndy, qp4.m1.d(lbVar.getContext().getString(R.string.ndx), j16)), 17, 0);
                }
            }
            i1Var.f198461i = new s6(lbVar);
            i1Var.f198469q = new t6(lbVar, this.f116596e);
            i1Var.f198453d = new u6(lbVar);
            lbVar.H1 = i1Var;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = lbVar.H1;
        if (i1Var2 != null && !i1Var2.i()) {
            i1Var2.u();
        }
        return oh5.f0.f319900a;
    }
}
