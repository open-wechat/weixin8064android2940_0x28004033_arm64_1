package com.tencent.mm.plugin.wallet_core.ui;

import wq4.gv2;

/* loaded from: classes2.dex */
public class v5 implements a65.a {
    public v5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "retCode: %s, retMsg: %s", Integer.valueOf(((gv2) fVar.f66523d).f400322d), ((gv2) fVar.f66523d).f400323e);
        return null;
    }
}
