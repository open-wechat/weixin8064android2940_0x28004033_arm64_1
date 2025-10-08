package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPreviewCoverUI f122114d;

    public tb(FinderPreviewCoverUI finderPreviewCoverUI) {
        this.f122114d = finderPreviewCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPreviewCoverUI.T6(this.f122114d, qc.f122009g, 1002);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
