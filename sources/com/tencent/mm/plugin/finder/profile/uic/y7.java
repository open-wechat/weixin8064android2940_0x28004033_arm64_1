package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117508d;

    public y7(lb lbVar) {
        this.f117508d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleAuthGenerator$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((lj2.j) ((oh5.n) this.f117508d.L1).getValue()).i();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleAuthGenerator$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
