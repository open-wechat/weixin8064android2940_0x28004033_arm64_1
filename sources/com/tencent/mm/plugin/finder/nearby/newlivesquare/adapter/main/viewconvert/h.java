package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.b91;

/* loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f114759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114760f;

    public h(c75.s0 s0Var, t tVar, ug2.c cVar) {
        this.f114758d = s0Var;
        this.f114759e = tVar;
        this.f114760f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        b91 b91Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f114758d;
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) s0Var.itemView.findViewById(R.id.lqa)).getAdapter();
        com.tencent.mm.protobuf.g gVar = null;
        tg2.e eVar = adapter instanceof tg2.e ? (tg2.e) adapter : null;
        ug2.c cVar = this.f114760f;
        if (eVar != null) {
            ug2.f fVar = (ug2.f) ((c75.c) ph5.n0.Y(eVar.H, eVar.B0(cVar.f372834f)));
            if (fVar != null && (b91Var = fVar.f372842d) != null) {
                gVar = b91Var.f395372e;
            }
        }
        t.n(this.f114759e, s0Var, cVar, gVar);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardConvert$bindAggregationCardContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
