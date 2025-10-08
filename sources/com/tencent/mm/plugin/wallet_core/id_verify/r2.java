package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class r2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169466d;

    public r2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169466d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169466d.f169273s.setText((String) obj);
    }
}
