package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class y2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169514d;

    public y2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169514d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169514d.f169274t.setEnabled(((Boolean) obj).booleanValue());
    }
}
