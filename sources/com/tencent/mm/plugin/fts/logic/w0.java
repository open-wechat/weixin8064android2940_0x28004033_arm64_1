package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;

/* loaded from: classes9.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f129480d;

    /* renamed from: e */
    public final /* synthetic */ FTS5SearchFeatureLogic$2 f129481e;

    public w0(FTS5SearchFeatureLogic$2 fTS5SearchFeatureLogic$2, CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f129481e = fTS5SearchFeatureLogic$2;
        this.f129480d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = this.f129481e.f129240d;
        if (z0Var.m(this.f129480d.f51400g.f214048c)) {
            ((com.tencent.mm.plugin.fts.t) z0Var.f129516e).b(65596, new x0(z0Var, true));
        }
    }
}
