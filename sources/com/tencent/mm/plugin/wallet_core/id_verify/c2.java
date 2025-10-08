package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169328d;

    public c2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169328d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169328d;
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(wcPayRealnameVerifyIdInputUI.getContext(), wcPayRealnameVerifyIdInputUI.I);
        b0Var.f198850t = new b2(this, b0Var);
        if (wcPayRealnameVerifyIdInputUI.B.f169454u.getValue() != null) {
            b0Var.i(((Integer) wcPayRealnameVerifyIdInputUI.B.f169454u.getValue()).intValue());
        }
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
