package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class n2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169427d;

    public n2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169427d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169427d.f169267m.setText((String) obj);
    }
}
