package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class x3 {

    /* renamed from: a, reason: collision with root package name */
    public x0 f136982a;

    public x3() {
        a();
    }

    public final void a() {
        this.f136982a = new x0();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_HK_CONFIG_STRING_SYNC, null);
        if (x8.K0(str)) {
            x0 x0Var = this.f136982a;
            x0Var.f136957e = 2000.0d;
            x0Var.f136956d = 100;
            x0Var.f136961i = 200.0d;
            x0Var.f136962m = 0.01d;
            x0Var.f136960h = 200.0d;
        } else {
            try {
                this.f136982a.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyHKConfigManager", "parseConfig exp, " + e16.getLocalizedMessage(), null);
                x0 x0Var2 = this.f136982a;
                x0Var2.f136957e = 2000.0d;
                x0Var2.f136956d = 100;
                x0Var2.f136961i = 200.0d;
                x0Var2.f136962m = 0.01d;
                x0Var2.f136960h = 200.0d;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHKConfigManager", "LuckyMoneyConfig init maxTotalAmount:" + this.f136982a.f136957e + " maxTotalNum:" + this.f136982a.f136956d + " perGroupMaxValue:" + this.f136982a.f136961i + " perMinValue:" + this.f136982a.f136962m + " perPersonMaxValue:" + this.f136982a.f136960h, null);
    }
}
