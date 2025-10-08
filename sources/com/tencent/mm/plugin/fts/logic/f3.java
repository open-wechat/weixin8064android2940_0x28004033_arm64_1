package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes7.dex */
public class f3 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final long f129312n;

    public f3(h3 h3Var, long j16) {
        this.f129312n = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "FTSDeleteMsgLogic.DeleteSingleMsgTask";
    }

    @Override // fs2.c
    public boolean i() {
        com.tencent.mm.plugin.fts.o oVar = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129185f;
        if (oVar == null) {
            return true;
        }
        oVar.g(this.f129312n);
        return true;
    }
}
