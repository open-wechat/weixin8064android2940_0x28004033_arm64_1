package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.a81;

/* loaded from: classes.dex */
public final class ue extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public ArrayList f122161d;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f122161d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("datalist");
            throw null;
        }
        if (arrayList != null) {
            return arrayList.size();
        }
        kotlin.jvm.internal.o.o("datalist");
        throw null;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        c75.s0 vh6 = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(vh6, "vh");
        ArrayList arrayList = this.f122161d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("datalist");
            throw null;
        }
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        a81 a81Var = (a81) obj;
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarL = p1Var.l();
        oe2.w wVar = new oe2.w(a81Var.getString(1), null, 2, null);
        View viewN = vh6.n(R.id.g26);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarL.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        TextView textView = (TextView) vh6.n(R.id.g27);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String string = a81Var.getString(0);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(vh6.f20431e, string));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        return new c75.s0(com.tencent.mm.ui.ad.b(p06.getContext()).inflate(R.layout.b8s, p06, false));
    }
}
