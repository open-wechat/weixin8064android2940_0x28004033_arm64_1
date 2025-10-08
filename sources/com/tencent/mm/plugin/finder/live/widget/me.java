package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class me implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ re f112499d;

    public me(re reVar) {
        this.f112499d = reVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        re reVar = this.f112499d;
        com.tencent.mm.plugin.finder.live.view.n6 n6Var = new com.tencent.mm.plugin.finder.live.view.n6(reVar.f111732d);
        n6Var.f110164y = new ne(reVar);
        n6Var.f110165z = new oe(reVar);
        int i16 = reVar.f113039t;
        int i17 = reVar.f113040u;
        n6Var.u();
        n6Var.f110162w = i16;
        n6Var.f110163x = i17;
        if (i16 == 0) {
            n6Var.x(true);
        } else if (i16 != 2) {
            n6Var.w(true);
        } else {
            n6Var.y(true);
        }
        reVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
