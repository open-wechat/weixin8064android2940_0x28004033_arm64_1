package com.tencent.mm.plugin.mall.ui;

import wq4.d96;
import wq4.jh5;

/* loaded from: classes4.dex */
public class w2 implements com.tencent.mm.plugin.wallet_core.utils.w1 {
    public w2(MallWalletUI mallWalletUI) {
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.w1
    public boolean a(jh5 jh5Var, Object... objArr) {
        return false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.w1
    public void b(jh5 jh5Var, Object... objArr) {
        String str;
        d96 d96Var;
        int i16 = jh5Var.f402373d;
        int i17 = 1;
        if (i16 == 1) {
            str = jh5Var.f402374e;
        } else if (i16 == 2 && (d96Var = jh5Var.f402375f) != null) {
            str = d96Var.f397241d;
            i17 = 2;
        } else if (i16 == 4 || i16 == 5) {
            str = jh5Var.f402374e;
            i17 = 3;
        } else {
            str = "";
            i17 = 0;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16502, 2, str, Integer.valueOf(i17));
    }
}
