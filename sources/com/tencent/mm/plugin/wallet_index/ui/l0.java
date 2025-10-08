package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;

/* loaded from: classes10.dex */
public class l0 implements UseCaseCallback {

    /* renamed from: a */
    public final /* synthetic */ WalletOpenViewProxyUI f171151a;

    public l0(WalletOpenViewProxyUI walletOpenViewProxyUI) {
        this.f171151a = walletOpenViewProxyUI;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        k0 k0Var = new k0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(k0Var, 500L, false);
    }
}
