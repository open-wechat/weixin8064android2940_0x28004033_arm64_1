package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.h53;

/* loaded from: classes2.dex */
public class y7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ z7 f168442a;

    public y7(z7 z7Var) {
        this.f168442a = z7Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "on get distribute preview finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return null;
        }
        h53 h53Var = (h53) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "on get distribute preview finish, retcode: %s, retmsg: %s url:%s", Integer.valueOf(h53Var.f400539d), h53Var.f400540e, h53Var.f400541f);
        if (h53Var.f400539d != 0) {
            return null;
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.b3.c(h53Var.f400542g);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168442a.f168457c.getContext(), h53Var.f400541f, true);
        return null;
    }
}
