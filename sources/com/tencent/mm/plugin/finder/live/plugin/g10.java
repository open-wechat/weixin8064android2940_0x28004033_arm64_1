package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class g10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m10 f106694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g10(m10 m10Var) {
        super(0);
        this.f106694d = m10Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        m10 m10Var = this.f106694d;
        if (m10Var.u0() == 0) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            View viewU1 = m10Var.u1();
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l(m10Var.A, 2);
            z52.h hVar = m10Var.f107389x;
            if (hVar == null || (str = hVar.field_rewardProductId) == null) {
                str = "";
            }
            lVarArr[1] = new oh5.l(m10Var.f107390y, str);
            Object text = ((TextView) ((oh5.n) m10Var.f107383r).getValue()).getText();
            lVarArr[2] = new oh5.l(m10Var.f107391z, text != null ? text : "");
            ((kq1.a) vVar).hc("view_clk", viewU1, ph5.c1.j(lVarArr), 25561);
            m10Var.t1();
        }
        return oh5.f0.f319900a;
    }
}
