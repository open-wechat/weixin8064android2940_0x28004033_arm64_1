package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class o3 extends fs2.c {
    public o3(s3 s3Var, k3 k3Var) {
    }

    @Override // fs2.c
    public String getName() {
        return "FTSClearUnReadCountTask";
    }

    @Override // fs2.c
    public boolean i() {
        rg0.j1.u().f345459f.i(null, "UPDATE rconversation SET unReadCount = 0;");
        return true;
    }
}
