package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ aa f109241d;

    public z9(aa aaVar) {
        this.f109241d = aaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorRandomMicBubble$refreshView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        aa aaVar = this.f109241d;
        com.tencent.mm.sdk.platformtools.m2.j(aaVar.f105950g, "close promote", null);
        kotlinx.coroutines.q2 q2Var = aaVar.f105956p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ((zd2.e5) aaVar.f105948e.a(zd2.e5.class)).f443750f.postValue(null);
        yc2.m2 m2Var = yc2.m2.P;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 42 ", null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorRandomMicBubble$refreshView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
