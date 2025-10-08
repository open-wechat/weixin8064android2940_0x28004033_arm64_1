package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class g0 implements com.tencent.mm.wallet_core.g {
    public g0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUI", "re", null);
        return null;
    }
}
