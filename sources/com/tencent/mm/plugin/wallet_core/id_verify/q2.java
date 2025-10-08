package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169461d;

    public q2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169461d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        boolean zEquals = "9999/12/31".equals(str);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169461d;
        if (zEquals) {
            wcPayRealnameVerifyIdInputUI.f169268n.setText(wcPayRealnameVerifyIdInputUI.getString(R.string.l48));
        } else {
            wcPayRealnameVerifyIdInputUI.f169268n.setText(str);
        }
    }
}
