package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.hl4;

/* loaded from: classes.dex */
public final class l50 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o50 f112408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i50 f112409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m50 f112410f;

    public l50(o50 o50Var, i50 i50Var, m50 m50Var) {
        this.f112408d = o50Var;
        this.f112409e = i50Var;
        this.f112410f = m50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WxRecyclerView wxRecyclerView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hl4 hl4Var = this.f112409e.f112057a;
        o50 o50Var = this.f112408d;
        o50Var.f112685J = hl4Var;
        this.f112410f.notifyDataSetChanged();
        if (o50Var.L == 2 && (wxRecyclerView = o50Var.H) != null) {
            wxRecyclerView.postDelayed(new k50(o50Var), 500L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
