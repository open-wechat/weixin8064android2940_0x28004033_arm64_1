package com.tencent.mm.plugin.fts.logic;

import com.tencent.wcdb.core.Database;

/* loaded from: classes9.dex */
public class n1 extends fs2.c {

    /* renamed from: n */
    public final /* synthetic */ FTS5SearchMessageLogic$3 f129369n;

    public n1(FTS5SearchMessageLogic$3 fTS5SearchMessageLogic$3) {
        this.f129369n = fTS5SearchMessageLogic$3;
    }

    @Override // fs2.c
    public boolean i() {
        this.f129369n.f129243d.f129296h.H(-200L, Database.DictDefaultMatchValue);
        return true;
    }

    public String toString() {
        return "ResetMessageCreateTimeCursor";
    }
}
