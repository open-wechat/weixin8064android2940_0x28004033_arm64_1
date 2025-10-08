package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f98862d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98863e;

    /* renamed from: f */
    public final /* synthetic */ TextView f98864f;

    /* renamed from: g */
    public final /* synthetic */ TextView f98865g;

    public t(x xVar, c75.s0 s0Var, TextView textView, TextView textView2) {
        this.f98862d = xVar;
        this.f98863e = s0Var;
        this.f98864f = textView;
        this.f98865g = textView2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x.n(this.f98862d, this.f98863e, false, 0L);
        TextView textView = this.f98865g;
        this.f98864f.postDelayed(new s(textView), 1000L);
        if (textView.getVisibility() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", textView, null, 25496);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
