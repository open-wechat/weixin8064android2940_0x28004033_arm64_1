package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class kd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121753d;

    public kd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121753d = finderSelectCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f121753d;
        if (finderSelectCoverUI.i7() && finderSelectCoverUI.getIntent().getIntExtra("key_cover_select_source", 0) == 0) {
            finderSelectCoverUI.j7(true);
        } else {
            finderSelectCoverUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
