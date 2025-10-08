package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class o2 extends fs2.c {

    /* renamed from: n */
    public final /* synthetic */ x2 f129383n;

    public o2(x2 x2Var, FTS5SearchServiceNotifyLogic$1 fTS5SearchServiceNotifyLogic$1) {
        this.f129383n = x2Var;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteAllServiceNotifyMsgTask";
    }

    @Override // fs2.c
    public boolean i() {
        this.f129383n.f129498h.k(es2.d.f223658e);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{mCount: %d}", 0);
    }
}
