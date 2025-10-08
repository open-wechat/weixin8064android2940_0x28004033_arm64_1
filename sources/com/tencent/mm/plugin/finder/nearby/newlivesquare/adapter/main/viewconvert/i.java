package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.b91;
import wq4.z81;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f114788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z81 f114791g;

    public i(t tVar, c75.s0 s0Var, ug2.c cVar, z81 z81Var) {
        this.f114788d = tVar;
        this.f114789e = s0Var;
        this.f114790f = cVar;
        this.f114791g = z81Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList anchor_group = this.f114791g.f415837v;
        kotlin.jvm.internal.o.f(anchor_group, "anchor_group");
        b91 b91Var = (b91) ph5.n0.Y(anchor_group, 0);
        t.n(this.f114788d, this.f114789e, this.f114790f, b91Var != null ? b91Var.f395372e : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
