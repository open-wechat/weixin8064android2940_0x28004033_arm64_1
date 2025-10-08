package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.gk0;
import wq4.ot4;
import wq4.x46;

/* loaded from: classes9.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSBizDetailUI f129814d;

    public n1(FTSBizDetailUI fTSBizDetailUI) {
        this.f129814d = fTSBizDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBizDetailUI$updateFooterView$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if (tag != null && (tag instanceof gk0)) {
            gk0 gk0Var = (gk0) tag;
            x46 x46Var = gk0Var.f399997d;
            String str = x46Var != null ? x46Var.f414009d : null;
            FTSBizDetailUI fTSBizDetailUI = this.f129814d;
            FTSBizDetailUI.W6(fTSBizDetailUI, str);
            ot4 ot4Var = fTSBizDetailUI.f129638z;
            if (ot4Var != null) {
                fTSBizDetailUI.Z6(gk0Var, ot4Var, 3);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI$updateFooterView$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
