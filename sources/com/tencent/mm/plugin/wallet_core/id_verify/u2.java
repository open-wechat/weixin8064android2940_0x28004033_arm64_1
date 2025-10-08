package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class u2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169483d;

    public u2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169483d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169483d;
        if (wcPayRealnameVerifyIdInputUI.A) {
            return;
        }
        wcPayRealnameVerifyIdInputUI.f169266i.setText(str);
    }
}
