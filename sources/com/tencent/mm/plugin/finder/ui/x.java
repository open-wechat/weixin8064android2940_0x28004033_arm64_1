package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f122230d;

    public x(FinderActivityDescUI finderActivityDescUI) {
        this.f122230d = finderActivityDescUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$showBottomSheet$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o9.i iVar = this.f122230d.f120793u;
        if (iVar != null) {
            iVar.hide();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$showBottomSheet$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
