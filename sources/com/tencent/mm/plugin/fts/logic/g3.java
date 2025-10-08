package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes7.dex */
public class g3 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129318n;

    /* renamed from: o, reason: collision with root package name */
    public final long f129319o;

    public g3(h3 h3Var, String str, long j16) {
        this.f129318n = str;
        this.f129319o = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "FTSDeleteMsgLogic.DeleteTalkerMsgByTimestamp";
    }

    @Override // fs2.c
    public boolean i() {
        com.tencent.mm.plugin.fts.o oVar = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129185f;
        if (oVar == null) {
            return true;
        }
        oVar.h(this.f129318n, this.f129319o);
        return true;
    }
}
