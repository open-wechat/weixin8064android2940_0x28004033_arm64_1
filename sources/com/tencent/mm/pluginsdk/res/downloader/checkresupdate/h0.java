package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import c70.p2;
import c70.q2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;

/* loaded from: classes8.dex */
public final class h0 extends com.tencent.mm.pluginsdk.res.downloader.model.n implements p2 {

    /* renamed from: c */
    public final rd5.f f179287c = new com.tencent.mm.pluginsdk.res.downloader.model.j(this, "MicroMsg.ResDownloader.CheckResUpdate.DecryptExecutor", 0, Integer.MAX_VALUE, new SynchronousQueue());

    public h0() {
        ((com.tencent.mm.feature.performance.q) ((q2) bv4.n0.c(q2.class))).getClass();
        nh.i0 i0Var = nh.i0.f311269a;
        synchronized (i0Var.a()) {
            i0Var.a().add(this);
        }
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.n
    public rd5.f c() {
        return this.f179287c;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.n
    public com.tencent.mm.pluginsdk.res.downloader.model.m e(com.tencent.mm.pluginsdk.res.downloader.model.k kVar) {
        return new g0((a) kVar);
    }

    public void g(boolean z16) {
        if (com.tencent.mm.matrix.c0.b(81) && z16 && !((ConcurrentHashMap) this.f179393b).isEmpty()) {
            m2.s("MicroMsg.ResDownloader.CheckResUpdate.DecryptExecutor", "#onAppLowEnergy, cancel all bg tasks", null);
            com.tencent.mm.matrix.c0.a(81);
            b();
        }
    }
}
