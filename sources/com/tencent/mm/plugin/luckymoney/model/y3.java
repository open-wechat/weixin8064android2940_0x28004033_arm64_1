package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes7.dex */
public class y3 extends y0 {
    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public String b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyLiveConfigManager", "[getConfigFromCache]", null);
        return (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_LIVECONFIG_STRING_SYNC, null);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public String d() {
        return "MicroMsg.LuckyMoneyLiveConfigManager";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public void h(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyLiveConfigManager", "[saveConfigToCache]", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_LIVECONFIG_STRING_SYNC, str);
    }
}
