package com.tencent.mm.plugin.lite.logic;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class s0 implements com.tencent.mm.plugin.downloader.model.g1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f135395d;

    public s0(y0 y0Var) {
        this.f135395d = y0Var;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        x0 x0Var = (x0) ((ConcurrentHashMap) this.f135395d.f135443d).get(Long.valueOf(j16));
        if (x0Var == null) {
            return;
        }
        ((ConcurrentHashMap) this.f135395d.f135443d).remove(Long.valueOf(j16));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppDownloadPkg", "cdn download fail, id: %d, errCode: %d, appId: %s. need http download.", Long.valueOf(j16), Integer.valueOf(i16), x0Var.f135429b.f262088a);
        y0 y0Var = this.f135395d;
        y0Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new w0(y0Var, x0Var));
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "onTaskFinished id:%s, savedFilePath:%s", Long.valueOf(j16), str);
        y0 y0Var = this.f135395d;
        x0 x0Var = (x0) ((ConcurrentHashMap) y0Var.f135443d).get(Long.valueOf(j16));
        if (x0Var == null) {
            return;
        }
        ((ConcurrentHashMap) y0Var.f135443d).remove(Long.valueOf(j16));
        y0Var.g(x0Var, str, "cdn");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        y0 y0Var = this.f135395d;
        x0 x0Var = (x0) ((ConcurrentHashMap) y0Var.f135443d).get(Long.valueOf(j16));
        if (x0Var == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        x0Var.f135434g = jCurrentTimeMillis;
        ((ConcurrentHashMap) y0Var.f135443d).put(Long.valueOf(j16), x0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "onTaskStarted id:%s, startDownloadTime:%d, savedFilePath:%s", Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), str);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppDownloadPkg", "onTaskRemoved id:%s", Long.valueOf(j16));
        y0 y0Var = this.f135395d;
        x0 x0Var = (x0) ((ConcurrentHashMap) y0Var.f135443d).get(Long.valueOf(j16));
        if (x0Var == null) {
            return;
        }
        Map map = y0Var.f135444e;
        hj1.q qVar = x0Var.f135429b;
        if (((ConcurrentHashMap) map).containsKey(qVar.f262091d)) {
            ((ConcurrentHashMap) y0Var.f135444e).remove(qVar.f262091d);
        }
        ((ConcurrentHashMap) y0Var.f135443d).remove(Long.valueOf(j16));
    }
}
