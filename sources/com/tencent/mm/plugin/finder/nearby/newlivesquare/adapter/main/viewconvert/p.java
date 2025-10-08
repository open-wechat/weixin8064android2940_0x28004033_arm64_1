package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f114928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114929e;

    public p(t tVar, c75.s0 s0Var) {
        this.f114928d = tVar;
        this.f114929e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindPlayTogetherBulletCard$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f114929e;
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        t.n(this.f114928d, s0Var, (ug2.c) obj, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindPlayTogetherBulletCard$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
