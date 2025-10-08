package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.le3;

/* loaded from: classes10.dex */
public class j0 extends com.tencent.mm.wallet_core.model.e {

    /* renamed from: f */
    public static j0 f136712f;

    public static j0 g() {
        if (f136712f == null) {
            f136712f = new j0();
        }
        return f136712f;
    }

    @Override // com.tencent.mm.wallet_core.model.e
    public void b(com.tencent.mm.modelbase.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetShowSourceAsyncLoader", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (((le3) fVar2).f403999d == 0) {
                try {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SNAPSHOT_STRING_SYNC, new String(((le3) fVar2).toByteArray(), wm5.a.f393986a));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetShowSourceAsyncLoader", e16, "", new Object[0]);
                }
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.model.e
    /* renamed from: f */
    public le3 a() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SNAPSHOT_STRING_SYNC, "");
        if (x8.K0(str)) {
            return null;
        }
        try {
            return (le3) new le3().parseFrom(str.getBytes(wm5.a.f393986a));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetShowSourceAsyncLoader", e16, "", new Object[0]);
            return null;
        }
    }
}
