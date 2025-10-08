package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class nc {
    public nc(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(com.tencent.mm.plugin.luckymoney.model.g0 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (!resp.f136655h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[handleResponseAndDoCheckNeedInterrupt] use old logic", null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_STRING_SYNC, "");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_USE_NEW_LOGIC_BOOLEAN_SYNC, Boolean.FALSE);
            return true;
        }
        com.tencent.mm.plugin.luckymoney.model.l lVar = com.tencent.mm.plugin.luckymoney.model.m.f136780e;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_USE_NEW_LOGIC_BOOLEAN_SYNC, Boolean.TRUE);
        if (resp.f136656i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[handleResponseAndDoCheckNeedInterrupt] use local cache", null);
            return true;
        }
        lVar.f(resp);
        return false;
    }
}
