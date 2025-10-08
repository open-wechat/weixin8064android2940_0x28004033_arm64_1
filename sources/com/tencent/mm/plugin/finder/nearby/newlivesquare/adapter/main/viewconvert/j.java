package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f114810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114812f;

    public j(t tVar, c75.s0 s0Var, ug2.c cVar) {
        this.f114810d = tVar;
        this.f114811e = s0Var;
        this.f114812f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.n(this.f114810d, this.f114811e, this.f114812f, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
