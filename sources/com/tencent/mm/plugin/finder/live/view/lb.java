package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.gt3;

/* loaded from: classes.dex */
public final class lb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110102d;

    /* renamed from: e */
    public final /* synthetic */ gt3 f110103e;

    public lb(wb wbVar, gt3 gt3Var) {
        this.f110102d = wbVar;
        this.f110103e = gt3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = false;
        gt3 gt3Var = this.f110103e;
        if (gt3Var == null || (string = gt3Var.getString(0)) == null) {
            string = "";
        }
        wb wbVar = this.f110102d;
        wb.Q(wbVar, string);
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        if (eVar != null) {
            yk2.a aVar = wbVar.R;
            if (aVar != null && (eVarU2 = aVar.U2()) != null && ((zd2.v0) eVarU2.a(zd2.v0.class)).P) {
                z16 = true;
            }
            w62.c.b(w62.c.f389175a, eVar, z16 ? 6 : 4, 8, null, 0, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
