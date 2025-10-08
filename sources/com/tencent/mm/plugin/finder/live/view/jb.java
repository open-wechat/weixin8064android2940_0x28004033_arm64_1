package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.lx1;

/* loaded from: classes.dex */
public final class jb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f110054d;

    /* renamed from: e */
    public final /* synthetic */ lx1 f110055e;

    public jb(wb wbVar, lx1 lx1Var) {
        this.f110054d = wbVar;
        this.f110055e = lx1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f110054d;
        yk2.a aVar = wbVar.R;
        if (aVar != null) {
            yk2.a.p(aVar, this.f110055e, null, 2, null);
        }
        yk2.a aVar2 = wbVar.R;
        if (aVar2 != null && (eVarU2 = aVar2.U2()) != null) {
            w62.c.b(w62.c.f389175a, eVarU2, 3, 8, null, 0, 24, null);
        }
        wbVar.g(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
