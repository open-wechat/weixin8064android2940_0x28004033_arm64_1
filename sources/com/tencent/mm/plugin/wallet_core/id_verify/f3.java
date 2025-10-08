package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169357d;

    public f3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169357d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169357d;
        wcPayRealnameVerifyIdInputUI.B.f169444h.setValue(Boolean.TRUE);
        WcPayRealnameVerifyIdInputUI.L6(wcPayRealnameVerifyIdInputUI);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
