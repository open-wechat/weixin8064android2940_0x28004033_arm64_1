package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class h2 extends fs2.c {

    /* renamed from: n */
    public String f129324n;

    /* renamed from: o */
    public final /* synthetic */ j2 f129325o;

    public h2(j2 j2Var) {
        this.f129325o = j2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteSOSHistoryTask";
    }

    @Override // fs2.c
    public boolean i() {
        ls2.g gVar = this.f129325o.f129334e;
        String str = this.f129324n;
        gVar.getClass();
        String str2 = String.format("DELETE FROM %s WHERE key = ?", "FTS5MetaSOSHistory");
        ((com.tencent.mm.plugin.fts.o) gVar.f300250g).j(str2, new String[]{str});
        return true;
    }
}
