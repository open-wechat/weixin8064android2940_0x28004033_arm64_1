package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMixCellUI f104661d;

    public qe(FinderMixCellUI finderMixCellUI) {
        this.f104661d = finderMixCellUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderMixCellUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMixCellUI finderMixCellUI = this.f104661d;
        if (!finderMixCellUI.isFinishing()) {
            finderMixCellUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderMixCellUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
