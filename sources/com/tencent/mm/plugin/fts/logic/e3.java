package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class e3 extends fs2.c {
    public e3(h3 h3Var, d3 d3Var) {
    }

    @Override // fs2.c
    public String getName() {
        return "FTSDeleteMsgLogic.DeleteAllMsgTask";
    }

    @Override // fs2.c
    public boolean i() {
        com.tencent.mm.plugin.fts.o oVar = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129185f;
        if (oVar == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        oVar.a();
        try {
            oVar.i(String.format("DROP TABLE %s;", "FTS5MetaMessage"));
            oVar.i(String.format("DROP TABLE %s;", "FTS5IndexMessage"));
            es2.u uVarKa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(4);
            uVarKa.destroy();
            uVarKa.create();
            oVar.d();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSIndexDB", "deleteAllMsg use time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return true;
        } catch (Throwable th6) {
            oVar.d();
            throw th6;
        }
    }
}
