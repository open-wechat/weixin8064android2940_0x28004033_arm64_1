package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public class j0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ WalletOpenViewProxyUI f171144a;

    public j0(WalletOpenViewProxyUI walletOpenViewProxyUI) {
        this.f171144a = walletOpenViewProxyUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        i0 i0Var = new i0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(i0Var, 500L, false);
    }
}
