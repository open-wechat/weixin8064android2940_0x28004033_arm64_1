package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class ed implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f121424e;

    public ed(FinderSelectCoverUI finderSelectCoverUI, float f16) {
        this.f121423d = finderSelectCoverUI;
        this.f121424e = f16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initCropLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSelectCoverUI finderSelectCoverUI = this.f121423d;
        int i16 = finderSelectCoverUI.W;
        float f16 = this.f121424e;
        if (i16 == 1) {
            FinderSelectCoverUI.T6(finderSelectCoverUI, f16, 2);
        } else if (i16 == 2) {
            FinderSelectCoverUI.T6(finderSelectCoverUI, f16, 1);
        }
        finderSelectCoverUI.f7();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initCropLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
