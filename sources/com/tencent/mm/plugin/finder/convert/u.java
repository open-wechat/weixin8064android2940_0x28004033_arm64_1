package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f98954d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98955e;

    /* renamed from: f */
    public final /* synthetic */ long f98956f;

    /* renamed from: g */
    public final /* synthetic */ TextView f98957g;

    public u(x xVar, c75.s0 s0Var, long j16, TextView textView) {
        this.f98954d = xVar;
        this.f98955e = s0Var;
        this.f98956f = j16;
        this.f98957g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x.n(this.f98954d, this.f98955e, false, this.f98956f);
        TextView textView = this.f98957g;
        if (textView.getVisibility() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", textView, null, 25496);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
