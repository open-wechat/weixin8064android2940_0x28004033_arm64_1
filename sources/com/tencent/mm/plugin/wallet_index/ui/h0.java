package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KHbRefundWayType;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import r53.i3;
import rg0.j1;
import wq4.pd4;

/* loaded from: classes10.dex */
public class h0 implements UseCaseCallback {
    public h0(WalletOpenViewProxyUI walletOpenViewProxyUI) {
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        int i16 = iTransmitKvData.getInt("refund_way");
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        if (i16 == KHbRefundWayType.LQ.ordinal()) {
            jLongValue = (jLongValue | 1) & (-3);
        } else if (i16 == KHbRefundWayType.ORIGIN.ordinal()) {
            jLongValue = (jLongValue & (-2)) | 2;
        }
        j1.i();
        j1.u().d().x(y2Var, Long.valueOf(jLongValue));
        pd4 pd4Var = new pd4();
        if ((jLongValue & 1) != 0) {
            pd4Var.f407295d = 1L;
            pd4Var.f407296e = 2L;
        } else if ((jLongValue & 2) != 0) {
            pd4Var.f407295d = 2L;
            pd4Var.f407296e = 1L;
        }
        m2.j("MicroMsg.WalletOpenViewProxyUI", "UseCaseCallback doSettingsOplog: extStatus: %s, set_bitmask: %s, clear_bitmask:%s", Long.toBinaryString(jLongValue), Long.toBinaryString(pd4Var.f407295d), Long.toBinaryString(pd4Var.f407296e));
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new s53.h0(218, pd4Var));
    }
}
