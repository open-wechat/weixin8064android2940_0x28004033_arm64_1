package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class t1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceBusiResultUI f148647d;

    public t1(RemittanceBusiResultUI remittanceBusiResultUI) {
        this.f148647d = remittanceBusiResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RemittanceBusiResultUI remittanceBusiResultUI = this.f148647d;
        if (remittanceBusiResultUI.F == 56) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 10, remittanceBusiResultUI.f147865q1, 0);
        }
        if (remittanceBusiResultUI.G == 65 && remittanceBusiResultUI.R != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiResultUI", "mFinishBtn mPayScene == WalletConstantsProtocal.MMPAY_PAY_SCENE_PERSONAL_PAYMENT_PROCESS", null);
            remittanceBusiResultUI.R.send(-1, null);
        }
        if (remittanceBusiResultUI.F == 71) {
            new BusiF2fPaySuccEvent().e();
        }
        remittanceBusiResultUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
