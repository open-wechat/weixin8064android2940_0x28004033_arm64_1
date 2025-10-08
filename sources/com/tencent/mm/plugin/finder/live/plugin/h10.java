package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class h10 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ m10 f106804d;

    public h10(m10 m10Var) {
        this.f106804d = m10Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        zd2.q0 q0Var = (zd2.q0) obj;
        m10 m10Var = this.f106804d;
        com.tencent.mm.sdk.platformtools.m2.j(m10Var.f107382q, "user send gift, dimiss, scene = " + q0Var.f444006b, null);
        int iOrdinal = q0Var.f444005a.ordinal();
        if (iOrdinal == 0) {
            ah0.v.V(new g10(m10Var));
            return;
        }
        if ((iOrdinal == 1 || iOrdinal == 2) && m10Var.u0() == 0) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            View viewU1 = m10Var.u1();
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l(m10Var.A, 1);
            z52.h hVar = m10Var.f107389x;
            if (hVar == null || (str = hVar.field_rewardProductId) == null) {
                str = "";
            }
            lVarArr[1] = new oh5.l(m10Var.f107390y, str);
            Object text = ((TextView) ((oh5.n) m10Var.f107383r).getValue()).getText();
            lVarArr[2] = new oh5.l(m10Var.f107391z, text != null ? text : "");
            ((kq1.a) vVar).hc("view_clk", viewU1, ph5.c1.j(lVarArr), 25561);
        }
    }
}
