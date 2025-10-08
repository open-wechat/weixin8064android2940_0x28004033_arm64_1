package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class n0 implements UseCaseCallback {
    public n0(WalletOpenViewProxyUI walletOpenViewProxyUI) {
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        m2.j("MicroMsg.WalletOpenViewProxyUI", "unbindCard: %s", Boolean.valueOf(iTransmitKvData.getBool("unbind_card")));
    }
}
