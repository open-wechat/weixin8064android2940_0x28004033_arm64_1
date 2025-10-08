package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f121656d;

    public i(FinderActivityDescUI finderActivityDescUI) {
        this.f121656d = finderActivityDescUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderActivityDescUI finderActivityDescUI = this.f121656d;
        if (!finderActivityDescUI.isFinishing()) {
            finderActivityDescUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
