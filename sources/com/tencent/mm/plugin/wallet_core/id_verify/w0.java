package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class w0 implements com.tencent.mm.wallet_core.g {
    public w0(WalletRealNameProcessProxyUI walletRealNameProcessProxyUI) {
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameProcessProxyUI", "realname end: %s", Integer.valueOf(i16));
        return new Intent();
    }
}
