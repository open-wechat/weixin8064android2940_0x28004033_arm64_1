package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class s2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169472d;

    public s2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169472d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169472d;
        if (num == null) {
            wcPayRealnameVerifyIdInputUI.f169269o.setText("");
        } else {
            wcPayRealnameVerifyIdInputUI.f169269o.setText(wcPayRealnameVerifyIdInputUI.I[num.intValue()]);
        }
    }
}
