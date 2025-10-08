package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.az4;
import wq4.yf5;

/* loaded from: classes10.dex */
public class d0 extends com.tencent.mm.wallet_core.model.e {
    @Override // com.tencent.mm.wallet_core.model.e
    public yf5 a() {
        if (((v) this.f200528c).f167700q == 2) {
            return null;
        }
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_LQT_PLAN_ADD_CACHE_STRING_SYNC, "");
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (az4) new az4().parseFrom(str.getBytes(wm5.a.f393986a));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CgiPlanIndexAsyncLoader", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.wallet_core.model.e
    public void b(com.tencent.mm.modelbase.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiPlanIndexAsyncLoader", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a));
        if (((v) this.f200528c).f167700q != 2 && fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (((az4) fVar2).f395173d == 0) {
                try {
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_LQT_PLAN_ADD_CACHE_STRING_SYNC, new String(((az4) fVar2).toByteArray(), wm5.a.f393986a));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CgiPlanIndexAsyncLoader", e16, "", new Object[0]);
                }
            }
        }
    }
}
