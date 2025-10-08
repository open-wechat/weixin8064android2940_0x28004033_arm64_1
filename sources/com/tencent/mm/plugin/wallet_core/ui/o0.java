package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShowWxPayAgreementsUI f170512d;

    public o0(ShowWxPayAgreementsUI showWxPayAgreementsUI) {
        this.f170512d = showWxPayAgreementsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ShowWxPayAgreementsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f170512d.f169818e.evaluateJavascript("marketingSwitchClosed()", new n0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ShowWxPayAgreementsUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
