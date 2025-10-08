package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class g2 extends fs2.c {

    /* renamed from: n */
    public final /* synthetic */ j2 f129317n;

    public g2(j2 j2Var) {
        this.f129317n = j2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteSOSHistoryTask";
    }

    @Override // fs2.c
    public boolean i() {
        ((com.tencent.mm.plugin.fts.o) this.f129317n.f129334e.f300250g).i(String.format("DELETE FROM %s ;", "FTS5MetaSOSHistory"));
        return true;
    }
}
