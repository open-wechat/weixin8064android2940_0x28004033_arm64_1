package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.wallet.balance.model.lqt.b3;
import wq4.xm4;

/* loaded from: classes4.dex */
public class p2 implements a65.a {
    public p2(MallWalletSectionCellView mallWalletSectionCellView) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletSectionCellView", "lqtOnClickRedDotReq end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        b3.c(((xm4) fVar.f66523d).f414478f);
        return null;
    }
}
