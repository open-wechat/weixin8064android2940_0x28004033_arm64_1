package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.pluginsdk.ui.span.a0;
import java.util.List;
import jk2.m0;
import oe2.o1;
import oe2.p1;
import oe2.w;
import pp2.w5;
import wq4.k82;
import x90.x;

/* loaded from: classes9.dex */
public final class l extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dtr;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kf2.e item = (kf2.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        k82 k82Var = item.f289106d;
        int i18 = k82Var.f402969m;
        p1 p1Var = p1.f319052a;
        if (i18 == 2) {
            fj0.d dVarA = p1Var.a();
            String str = k82Var.f402964e;
            w wVar = new w(str != null ? str : "", null, 2, null);
            View viewN = holder.n(R.id.f42267rx0);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN, p1Var.h(o1.f319029h));
        } else {
            fj0.d dVarL = p1Var.l();
            String str2 = k82Var.f402964e;
            w wVar2 = new w(str2 != null ? str2 : "", null, 2, null);
            View viewN2 = holder.n(R.id.f42267rx0);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            dVarL.c(wVar2, (ImageView) viewN2, p1Var.h(o1.f319029h));
        }
        TextView textView = (TextView) holder.n(R.id.f42268rx1);
        Context context = holder.f20431e;
        if (textView != null) {
            TextView textView2 = (TextView) holder.n(R.id.f42268rx1);
            bv4.m mVarC = n0.c(m0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            w5 w5Var = (w5) mVarC;
            x xVar = (x) n0.c(x.class);
            String str3 = k82Var.f402963d;
            ((w90.e) xVar).getClass();
            textView2.setText(w5.u5(w5Var, a0.i(context, str3), (int) textView.getTextSize(), false, null, 0, null, 56, null));
        }
        TextView textView3 = (TextView) holder.n(R.id.f42269rx2);
        x xVar2 = (x) n0.c(x.class);
        String str4 = k82Var.f402965f;
        ((w90.e) xVar2).getClass();
        textView3.setText(a0.i(context, str4));
        ((TextView) holder.n(R.id.f42270rx3)).setText(w2.k(context, k82Var.f402967h * 1000));
        if (k82Var.f402966g == 0) {
            ((TextView) holder.n(R.id.rwz)).setText(context.getString(R.string.mrg));
        } else {
            ((TextView) holder.n(R.id.rwz)).setText(context.getString(R.string.mri, String.valueOf(k82Var.f402966g)));
        }
    }
}
