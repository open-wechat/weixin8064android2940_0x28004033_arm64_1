package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.WxPayPrivacyDutyResultEvent;
import dl.c30;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowWxPayAgreementsUI f170533d;

    public p0(ShowWxPayAgreementsUI showWxPayAgreementsUI) {
        this.f170533d = showWxPayAgreementsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ShowWxPayAgreementsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WxPayPrivacyDutyResultEvent wxPayPrivacyDutyResultEvent = new WxPayPrivacyDutyResultEvent();
        c30 c30Var = wxPayPrivacyDutyResultEvent.f52343g;
        c30Var.f212461a = false;
        c30Var.f212462b = false;
        wxPayPrivacyDutyResultEvent.e();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15236, 3);
        this.f170533d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ShowWxPayAgreementsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
