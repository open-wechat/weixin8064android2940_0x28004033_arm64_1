package com.tencent.mm.plugin.fts.logic;

import com.tencent.wcdb.core.Database;

/* loaded from: classes9.dex */
public class k2 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FTS5SearchServiceNotifyLogic$1 f129347n;

    public k2(FTS5SearchServiceNotifyLogic$1 fTS5SearchServiceNotifyLogic$1) {
        this.f129347n = fTS5SearchServiceNotifyLogic$1;
    }

    @Override // fs2.c
    public boolean i() {
        this.f129347n.f129245d.f129498h.H(-201L, Database.DictDefaultMatchValue);
        return true;
    }

    public String toString() {
        return "ResetNotifyServiceCreateTimeCursor";
    }
}
