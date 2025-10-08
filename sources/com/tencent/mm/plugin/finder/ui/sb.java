package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class sb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPreviewCoverUI f122068d;

    public sb(FinderPreviewCoverUI finderPreviewCoverUI) {
        this.f122068d = finderPreviewCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPreviewCoverUI.T6(this.f122068d, qc.f122008f, 1001);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderPreviewCoverUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
