package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifySuccessUI f169344d;

    public d4(WcPayRealnameVerifySuccessUI wcPayRealnameVerifySuccessUI) {
        this.f169344d = wcPayRealnameVerifySuccessUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifySuccessUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifySuccessUI wcPayRealnameVerifySuccessUI = this.f169344d;
        com.tencent.mm.wallet_core.a.c(wcPayRealnameVerifySuccessUI.getContext(), wcPayRealnameVerifySuccessUI.getInput(), 0);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifySuccessUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
