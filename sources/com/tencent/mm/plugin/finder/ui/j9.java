package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121720d;

    public j9(FinderMediaPreviewUI finderMediaPreviewUI) {
        this.f121720d = finderMediaPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderMediaPreviewUI$initSeekBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderMediaPreviewUI.A;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121720d;
        finderMediaPreviewUI.U6().setIsPlay(finderMediaPreviewUI.V6(false));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderMediaPreviewUI$initSeekBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
