package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShareProductUI f121850d;

    public n8(FinderLiveShareProductUI finderLiveShareProductUI) {
        this.f121850d = finderLiveShareProductUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderLiveShareProductUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f121850d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderLiveShareProductUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
