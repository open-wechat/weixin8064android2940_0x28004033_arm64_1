package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class c50 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w50 f106189d;

    public c50(w50 w50Var) {
        this.f106189d = w50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w50 w50Var = this.f106189d;
        w50Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "onClickContinueBtn", null);
        yc2.m2 m2Var = yc2.m2.f434125y0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 55 ", null);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
        ((zd2.d4) w50Var.P0(zd2.d4.class)).Q = 2;
        ((zd2.d4) w50Var.P0(zd2.d4.class)).P.postValue(Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
