package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.luckymoney.ui.vc;

/* loaded from: classes10.dex */
public class b2 implements a65.a {
    public b2(r2 r2Var) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi] resp, errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        if (fVar2 == null) {
            return null;
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi] resp\uff0cuse_new_logic: %s\u3001force_use_local_cache: %s", Boolean.valueOf(((g0) fVar2).f136655h), Boolean.valueOf(((g0) fVar.f66523d).f136656i));
            vc.f138919d.a((g0) fVar.f66523d);
        }
        return Boolean.TRUE;
    }
}
