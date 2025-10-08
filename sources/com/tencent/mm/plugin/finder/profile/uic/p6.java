package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117222d;

    public p6(lb lbVar) {
        this.f117222d = lbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$checkHeaderUIState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lb lbVar = this.f117222d;
        lbVar.V1 = kotlinx.coroutines.l.d(lbVar.getMainScope(), null, null, new e7(lbVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$checkHeaderUIState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
