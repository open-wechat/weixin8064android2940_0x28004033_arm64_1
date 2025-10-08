package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAggregationSettingUI f121769d;

    public l0(FinderAggregationSettingUI finderAggregationSettingUI) {
        this.f121769d = finderAggregationSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderAggregationSettingUI finderAggregationSettingUI = this.f121769d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderAggregationSettingUI.getContext(), 1, true);
        i1Var.q(finderAggregationSettingUI.getContext().getResources().getString(R.string.maj), 17, 0);
        i1Var.f198461i = new i0(finderAggregationSettingUI);
        i1Var.f198469q = new k0(finderAggregationSettingUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderAggregationSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
