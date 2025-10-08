package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSActionBarSearchView f129979d;

    public t(FTSActionBarSearchView fTSActionBarSearchView) {
        this.f129979d = fTSActionBarSearchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSActionBarSearchView fTSActionBarSearchView = this.f129979d;
        fTSActionBarSearchView.c();
        fTSActionBarSearchView.k();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
