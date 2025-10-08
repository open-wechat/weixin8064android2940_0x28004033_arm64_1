package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.lx1;
import wq4.nx1;

/* loaded from: classes.dex */
public final class nb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110169d;

    /* renamed from: e */
    public final /* synthetic */ lx1 f110170e;

    /* renamed from: f */
    public final /* synthetic */ nx1 f110171f;

    public nb(wb wbVar, lx1 lx1Var, nx1 nx1Var) {
        this.f110169d = wbVar;
        this.f110170e = lx1Var;
        this.f110171f = nx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f110169d;
        yk2.a aVar = wbVar.R;
        if (aVar != null) {
            yk2.a.p(aVar, this.f110170e, null, 2, null);
        }
        yk2.a aVar2 = wbVar.R;
        if (aVar2 != null && (eVarU2 = aVar2.U2()) != null) {
            w62.c cVar = w62.c.f389175a;
            String string = this.f110171f.getString(3);
            if (string == null) {
                string = "";
            }
            w62.c.b(cVar, eVarU2, 3, 3, string, 0, 16, null);
        }
        wbVar.g(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
