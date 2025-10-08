package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KUserService;
import wq4.et6;

/* loaded from: classes4.dex */
public class c implements KUserService {
    @Override // com.tencent.kinda.gen.KUserService
    public String city() {
        et6 et6Var = new et6();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WCPAY_LOCATION_CACHE_CONFIG_STRING_SYNC, "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        try {
            et6Var.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            return et6Var.f398511g;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("KindaUserInfoServiceImpl", "parse cacheString exp, " + e16.getLocalizedMessage(), null);
            return "";
        }
    }

    @Override // com.tencent.kinda.gen.KUserService
    public long localBalance() {
        return ((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_NEW_BALANCE_LONG_SYNC, 0L)).longValue();
    }

    @Override // com.tencent.kinda.gen.KUserService
    public String province() {
        et6 et6Var = new et6();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WCPAY_LOCATION_CACHE_CONFIG_STRING_SYNC, "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        try {
            et6Var.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            return et6Var.f398510f;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("KindaUserInfoServiceImpl", "parse cacheString exp, " + e16.getLocalizedMessage(), null);
            return "";
        }
    }

    @Override // com.tencent.kinda.gen.KUserService
    public void updateBalance(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("KindaUserInfoServiceImpl", "wallet balance: %s", Long.valueOf(j16));
        rf4.v1 v1VarR = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().r();
        v1VarR.field_wallet_balance = j16;
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_NEW_BALANCE_LONG_SYNC, Long.valueOf(v1VarR.field_wallet_balance));
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().H(v1VarR);
    }

    @Override // com.tencent.kinda.gen.KUserService
    public void updateLqtBalance(long j16) {
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_NEW_LQT_LONG_SYNC, Long.valueOf(j16));
    }

    @Override // com.tencent.kinda.gen.KUserService
    public void updateUserInfo(ITransmitKvData iTransmitKvData) {
        com.tencent.mm.sdk.platformtools.m2.j("KindaUserInfoService", "updateUserInfo", null);
    }
}
