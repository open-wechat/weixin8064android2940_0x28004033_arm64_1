package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148660e;

    public u0(RemittanceBaseUI remittanceBaseUI, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        this.f148660e = remittanceBaseUI;
        this.f148659d = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RemittanceBaseUI remittanceBaseUI = this.f148660e;
        remittanceBaseUI.showLoading();
        com.tencent.mm.plugin.remittance.model.q0 q0Var = this.f148659d;
        remittanceBaseUI.Z6(q0Var.f147654d, remittanceBaseUI.f147815g, remittanceBaseUI.R, q0Var);
        if (remittanceBaseUI.f147820n == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 12, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 3, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
