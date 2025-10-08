package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class gb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f109974d;

    /* renamed from: e */
    public final /* synthetic */ int f109975e;

    public gb(wb wbVar, int i16) {
        this.f109974d = wbVar;
        this.f109975e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        tb2.e eVarU2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f109974d;
        yk2.a aVar = wbVar.R;
        if (aVar != null && (eVarU2 = aVar.U2()) != null) {
            w62.c.b(w62.c.f389175a, eVarU2, 8, 15, null, 0, 24, null);
        }
        di5.p pVar = wbVar.W;
        if (pVar != null) {
            pVar.invoke(20, Integer.valueOf(this.f109975e));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
