package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.gen.DownloadAction;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f135402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hj1.q f135403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.h f135404f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f135405g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c2 f135406h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0 f135407i;

    public t0(y0 y0Var, LiteAppReporter liteAppReporter, hj1.q qVar, com.tencent.mm.plugin.lite.api.h hVar, String str, c2 c2Var) {
        this.f135407i = y0Var;
        this.f135402d = liteAppReporter;
        this.f135403e = qVar;
        this.f135404f = hVar;
        this.f135405g = str;
        this.f135406h = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.lite.w.initLib();
        hj1.q qVar = this.f135403e;
        LiteAppReporter liteAppReporter = this.f135402d;
        if (liteAppReporter == null) {
            liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(qVar.f262088a);
        }
        LiteAppReporter liteAppReporter2 = liteAppReporter;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 93L, 1L);
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        String str = qVar.f262091d;
        t0Var.f91787a = str;
        t0Var.f91790d = qVar.f262092e;
        t0Var.f91792f = 2;
        t0Var.f91796j = false;
        t0Var.B = false;
        t0Var.C = qVar.f262107t;
        y0 y0Var = this.f135407i;
        if (((ConcurrentHashMap) y0Var.f135444e).containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", qVar.f262091d + " is downloading", null);
            com.tencent.mm.plugin.lite.api.h hVar = this.f135404f;
            if (hVar != null) {
                hVar.fail(qVar.f262088a, 8);
                return;
            }
            return;
        }
        if (liteAppReporter2 != null) {
            liteAppReporter2.logDownload(DownloadAction.DOWNLOAD_PACKAGE, qVar.f262102o);
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        long jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        y0 y0Var2 = this.f135407i;
        x0 x0Var = new x0(y0Var2, "downloadLiteAppPkg", this.f135403e, this.f135405g, liteAppReporter2, this.f135404f, null);
        x0Var.f135433f = this.f135406h;
        ((ConcurrentHashMap) y0Var2.f135443d).put(Long.valueOf(jB), x0Var);
        ((ConcurrentHashMap) y0Var.f135444e).put(qVar.f262091d, x0Var);
        ((ConcurrentHashMap) y0Var.f135445f).put(qVar.f262091d, Long.valueOf(jB));
    }
}
