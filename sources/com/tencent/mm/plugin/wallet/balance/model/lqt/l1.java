package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.zm4;

/* loaded from: classes10.dex */
public class l1 {

    /* renamed from: b */
    public static l1 f167662b;

    /* renamed from: a */
    public zm4 f167663a;

    public static l1 b() {
        if (f167662b == null) {
            f167662b = new l1();
        }
        return f167662b;
    }

    public zm4 a() {
        if (this.f167663a == null) {
            String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_LQT_REDEEM_CACHE_STRING_SYNC, "");
            if (!x8.K0(str)) {
                try {
                    this.f167663a = (zm4) new zm4().parseFrom(str.getBytes(wk5.c.f393262c));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LqtOnClickRedeemCache", e16, "", new Object[0]);
                }
            }
        }
        return this.f167663a;
    }

    public void c(zm4 zm4Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtOnClickRedeemCache", "setCache OnClickRedeemRes balance %s, bank_balance %s, lq_balance %s", Integer.valueOf(zm4Var.f416205f), Integer.valueOf(zm4Var.f416207h), Integer.valueOf(zm4Var.f416206g));
        this.f167663a = zm4Var;
        try {
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_LQT_REDEEM_CACHE_STRING_SYNC, new String(zm4Var.toByteArray(), wk5.c.f393262c));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LqtOnClickRedeemCache", e16, "", new Object[0]);
        }
        if (yy0.o1.T) {
            zm4 zm4Var2 = this.f167663a;
            zm4Var2.f416205f = 100000000;
            zm4Var2.f416207h = 50000000;
            zm4Var2.f416206g = 50000000;
        }
    }
}
