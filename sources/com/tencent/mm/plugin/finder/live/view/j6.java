package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f110048d;

    public j6(n6 n6Var) {
        this.f110048d = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n6 n6Var = this.f110048d;
        n6Var.a();
        di5.p pVar = n6Var.f110164y;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(n6Var.f110162w), Integer.valueOf(n6Var.f110163x));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
