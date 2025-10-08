package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class b50 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w50 f106054d;

    public b50(w50 w50Var) {
        this.f106054d = w50Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClickCloseBtn,currentState:");
        w50 w50Var = this.f106054d;
        sb6.append(w50Var.f108804q);
        sb6.append(",linkMicWait:");
        sb6.append(((zd2.d4) w50Var.P0(zd2.d4.class)).p4());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", sb6.toString(), null);
        wl0 wl0Var = w50Var.f108804q;
        if (wl0Var == wl0.f108901e) {
            if (((zd2.d4) w50Var.P0(zd2.d4.class)).p4()) {
                yc2.m2 m2Var = yc2.m2.f434112p1;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 57 ", null);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
                if (w50Var.f108813z == null) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(w50Var.f3734d.getContext(), 1, true);
                    w50Var.f108813z = i1Var;
                    i1Var.L1 = true;
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = w50Var.f108813z;
                if (i1Var2 != null) {
                    i1Var2.U1 = false;
                }
                if (i1Var2 != null) {
                    i1Var2.f198461i = new i50(w50Var);
                }
                if (i1Var2 != null) {
                    i1Var2.f198469q = new j50(w50Var);
                }
                if (i1Var2 != null) {
                    i1Var2.p(new k50(w50Var));
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = w50Var.f108813z;
                if (i1Var3 != null) {
                    i1Var3.u();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "onClickCloseBtn,linkMicWait:false", null);
            }
        } else if (wl0Var == wl0.f108902f) {
            yc2.m2 m2Var2 = yc2.m2.f434106l1;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 56 ", null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var2, "", -1, -1);
            w50Var.u1();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
