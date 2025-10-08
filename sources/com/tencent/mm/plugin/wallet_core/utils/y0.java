package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.o3;
import nt0.b2;

/* loaded from: classes7.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f170970a = new y0();

    public final boolean a() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_show_pay_entrance_switch", "0").equals("0")) {
            return false;
        }
        return !(wk5.i0.n(b2.q(), "CN", true) || wk5.i0.n(b2.q(), "HK", true));
    }

    public final boolean b() {
        return !a() || (nt0.w1.j() & 2199023255552L) == 0;
    }

    public final void c(Context context, di5.l onSwitch) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSwitch, "onSwitch");
        boolean zB = b();
        o3 o3Var = new o3(context, 1, 0, true);
        o3Var.m(context.getResources().getString(R.string.f46319sg), context.getResources().getString(zB ? R.string.f46327so : R.string.meo));
        o3Var.o(zB ? 2 : 0);
        o3Var.u(context.getResources().getColor(R.color.a0c));
        w0 w0Var = new w0(o3Var);
        x0 x0Var = new x0(zB, onSwitch, o3Var);
        o3Var.D = w0Var;
        o3Var.E = x0Var;
        View viewInflate = ad.b(context).inflate(R.layout.e17, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.sof);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.sod);
        kotlin.jvm.internal.o.d(textView);
        sj.b(textView);
        if (zB) {
            textView.setText(R.string.n__);
            textView2.setVisibility(8);
        } else {
            textView.setText(R.string.n_b);
            textView2.setVisibility(0);
        }
        o3Var.j(viewInflate);
        o3Var.A();
    }
}
