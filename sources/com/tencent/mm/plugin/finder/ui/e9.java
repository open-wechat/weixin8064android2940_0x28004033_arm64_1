package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121418d;

    public e9(FinderMediaPreviewUI finderMediaPreviewUI) {
        this.f121418d = finderMediaPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderMediaPreviewUI$checkPlay$1$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderMediaPreviewUI.A;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121418d;
        if (finderMediaPreviewUI.U6().getVisibility() == 0) {
            finderMediaPreviewUI.U6().setVisibility(8);
        } else {
            finderMediaPreviewUI.U6().setVisibility(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderMediaPreviewUI$checkPlay$1$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
