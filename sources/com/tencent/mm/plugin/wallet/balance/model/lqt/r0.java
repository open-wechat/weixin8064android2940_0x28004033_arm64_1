package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.xm4;

/* loaded from: classes4.dex */
public class r0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f167685a;

    public r0(s0 s0Var, e65.b bVar) {
        this.f167685a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickRedDotReq end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b3.c(((xm4) fVar.f66523d).f414478f);
        }
        e65.b bVar = this.f167685a;
        if (bVar == null) {
            return null;
        }
        bVar.resume();
        return null;
    }
}
