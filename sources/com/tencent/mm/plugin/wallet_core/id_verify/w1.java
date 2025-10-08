package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169502d;

    public w1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169502d = wcPayRealnameVerifyCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169502d;
        intent.setClassName(wcPayRealnameVerifyCodeUI.getContext(), "com.tencent.mm.ui.tools.CountryCodeUI");
        wcPayRealnameVerifyCodeUI.startActivityForResult(intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
