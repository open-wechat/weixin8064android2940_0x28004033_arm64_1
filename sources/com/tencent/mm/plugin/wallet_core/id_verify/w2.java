package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class w2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169503d;

    public w2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169503d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169503d.f169270p.setText((String) obj);
    }
}
