package com.tencent.mm.ui.chatting.viewitems;

import wq4.s12;

/* loaded from: classes9.dex */
public final class y implements com.tencent.mm.storage.d8 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f193074d;

    /* renamed from: e, reason: collision with root package name */
    public final xb5.n f193075e;

    /* renamed from: f, reason: collision with root package name */
    public final xb5.n f193076f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f193077g;

    public y(com.tencent.mm.storage.i8 i8Var) {
        this.f193074d = i8Var;
        xb5.n nVar = xb5.n.f422291g;
        this.f193075e = nVar;
        this.f193076f = nVar;
        rn0.q qVarU = rn0.q.u(i8Var != null ? i8Var.X1() : null);
        if (qVarU != null) {
            s12 s12Var = ((pp2.c) qVarU.x(pp2.c.class)).f329411b;
            xb5.n nVarCd = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Cd(s12Var, false);
            this.f193075e = nVarCd;
            xb5.n nVarCd2 = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Cd(s12Var, true);
            this.f193076f = nVarCd2;
            com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", "localLiveState:" + nVarCd + ", cacheLiveState:" + nVarCd2, null);
        }
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        y yVar = (y) obj;
        if (this.f193074d != null) {
            if ((yVar != null ? yVar.f193074d : null) != null) {
                StringBuilder sb6 = new StringBuilder("needInvalidate:");
                sb6.append(this.f193077g);
                sb6.append(", old.localLiveState:");
                xb5.n nVar = this.f193075e;
                sb6.append(nVar);
                sb6.append(", new.localLiveState:");
                sb6.append(yVar.f193075e);
                sb6.append(", new.cacheLiveState:");
                xb5.n nVar2 = yVar.f193076f;
                sb6.append(nVar2);
                com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", sb6.toString(), null);
                if (!this.f193077g && (nVar2 != yVar.f193075e || nVar2 != nVar)) {
                    return true;
                }
            }
        }
        return false;
    }
}
