package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;

/* loaded from: classes10.dex */
public class x2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169507d;

    public x2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169507d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f169507d.f169265h.setText(((Profession) obj).f169402d);
    }
}
