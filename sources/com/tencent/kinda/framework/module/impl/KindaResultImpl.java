package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.IKindaResult;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import dl.r10;

/* loaded from: classes10.dex */
public class KindaResultImpl implements IKindaResult {
    @Override // com.tencent.kinda.gen.IKindaResult
    public void apppayEnd(int i16, String str) {
        WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
        r10 r10Var = walletPayResultEvent.f52306g;
        if (i16 == 0) {
            r10Var.f213971c = -1;
        } else {
            r10Var.f213971c = 0;
        }
        r10Var.f213972d = str;
        walletPayResultEvent.e();
    }
}
