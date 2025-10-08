package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.jw4;
import wq4.yf5;

/* loaded from: classes10.dex */
public class c0 extends com.tencent.mm.wallet_core.model.e {
    @Override // com.tencent.mm.wallet_core.model.e
    public yf5 a() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LQT_PLAN_INDEX_CACHE_STRING_SYNC, "");
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (jw4) new jw4().parseFrom(str.getBytes(wm5.a.f393986a));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CgiPlanIndexAsyncLoader", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.wallet_core.model.e
    public void b(com.tencent.mm.modelbase.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiPlanIndexAsyncLoader", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (((jw4) fVar2).f402722d == 0) {
                try {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_PLAN_INDEX_CACHE_STRING_SYNC, new String(((jw4) fVar2).toByteArray(), wm5.a.f393986a));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CgiPlanIndexAsyncLoader", e16, "", new Object[0]);
                }
            }
        }
    }
}
