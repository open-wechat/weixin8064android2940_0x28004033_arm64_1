package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ aa f108963d;

    public x9(aa aaVar) {
        this.f108963d = aaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorRandomMicBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc2.m2 m2Var = yc2.m2.N;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 41 ", null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
        aa aaVar = this.f108963d;
        ((zd2.d4) aaVar.f105948e.a(zd2.d4.class)).Q = 3;
        ((zd2.d4) aaVar.f105948e.a(zd2.d4.class)).P.postValue(Boolean.TRUE);
        ((zd2.e5) aaVar.f105948e.a(zd2.e5.class)).f443750f.postValue(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorRandomMicBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
