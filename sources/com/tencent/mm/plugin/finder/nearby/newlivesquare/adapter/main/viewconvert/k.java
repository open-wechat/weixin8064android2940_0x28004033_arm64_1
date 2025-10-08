package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.i91;
import wq4.z81;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f114831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114833f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z81 f114834g;

    public k(t tVar, c75.s0 s0Var, ug2.c cVar, z81 z81Var) {
        this.f114831d = tVar;
        this.f114832e = s0Var;
        this.f114833f = cVar;
        this.f114834g = z81Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$root$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList product_group = this.f114834g.f415838w;
        kotlin.jvm.internal.o.f(product_group, "product_group");
        i91 i91Var = (i91) ph5.n0.Y(product_group, 0);
        t.n(this.f114831d, this.f114832e, this.f114833f, i91Var != null ? i91Var.f401418g : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$root$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
