package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes7.dex */
public class v4 extends y0 {
    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public String b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUnionConfigManager", "[getConfigFromCache]", null);
        return (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_UNION_CONFIG_STRING_SYNC, null);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public String d() {
        return "MicroMsg.LuckyMoneyUnionConfigManager";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y0
    public void h(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUnionConfigManager", "[saveConfigToCache]", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_UNION_CONFIG_STRING_SYNC, str);
    }
}
