package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.ot4;

/* loaded from: classes9.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSBizDetailUI f129803d;

    public l1(FTSBizDetailUI fTSBizDetailUI) {
        this.f129803d = fTSBizDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBizDetailUI$getFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSBizDetailUI fTSBizDetailUI = this.f129803d;
        FTSBizDetailUI.W6(fTSBizDetailUI, fTSBizDetailUI.f129597n);
        ot4 ot4Var = fTSBizDetailUI.f129638z;
        if (ot4Var != null) {
            fTSBizDetailUI.a7(ot4Var, 3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI$getFooterView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
