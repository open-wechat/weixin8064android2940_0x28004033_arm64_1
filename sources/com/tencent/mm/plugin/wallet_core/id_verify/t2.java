package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class t2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169477d;

    public t2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169477d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169477d.f169271q.setText((String) obj);
    }
}
