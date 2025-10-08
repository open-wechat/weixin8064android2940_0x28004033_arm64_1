package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KHbRefundWayType;
import com.tencent.kinda.gen.UseCaseCallback;
import wq4.pd4;

/* loaded from: classes10.dex */
public class d2 implements UseCaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f168971a;

    public d2(WalletPasswordSettingUI walletPasswordSettingUI, com.tencent.mm.ui.base.preference.r rVar) {
        this.f168971a = rVar;
    }

    @Override // com.tencent.kinda.gen.UseCaseCallback
    public void call(ITransmitKvData iTransmitKvData) {
        int i16 = iTransmitKvData.getInt("refund_way");
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        if (i16 == KHbRefundWayType.LQ.ordinal()) {
            jLongValue = (jLongValue | 1) & (-3);
        } else if (i16 == KHbRefundWayType.ORIGIN.ordinal()) {
            jLongValue = (jLongValue & (-2)) | 2;
        }
        rg0.j1.i();
        rg0.j1.u().d().x(y2Var, Long.valueOf(jLongValue));
        pd4 pd4Var = new pd4();
        if ((jLongValue & 1) != 0) {
            pd4Var.f407295d = 1L;
            pd4Var.f407296e = 2L;
        } else if ((jLongValue & 2) != 0) {
            pd4Var.f407295d = 2L;
            pd4Var.f407296e = 1L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPasswordSettingUI", "UseCaseCallback doSettingsOplog: extStatus: %s, set_bitmask: %s, clear_bitmask:%s", Long.toBinaryString(jLongValue), Long.toBinaryString(pd4Var.f407295d), Long.toBinaryString(pd4Var.f407296e));
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(218, pd4Var));
        ((com.tencent.mm.ui.base.preference.h0) this.f168971a).notifyDataSetChanged();
    }
}
