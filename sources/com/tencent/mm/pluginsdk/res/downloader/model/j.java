package com.tencent.mm.pluginsdk.res.downloader.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes8.dex */
public class j extends rd5.f {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ n f179379v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, String str, int i16, int i17, BlockingQueue blockingQueue) {
        super(str, i16, i17, blockingQueue);
        this.f179379v = nVar;
    }

    @Override // rd5.f
    public void b(Runnable runnable, Throwable th6) {
        if (!(runnable instanceof l)) {
            m2.j("MicroMsg.ResDownloader.IOWorker", "r = %s is not RequestFutureTask<?>", runnable.getClass().getSimpleName());
            return;
        }
        l lVar = (l) runnable;
        n nVar = this.f179379v;
        ((ConcurrentHashMap) nVar.f179393b).remove(lVar.f179382d.a());
        ((ConcurrentHashMap) nVar.f179392a).remove(lVar.f179382d.a());
    }

    @Override // rd5.f
    public void c(Thread thread, Runnable runnable) {
        if (!(runnable instanceof l)) {
            m2.j("MicroMsg.ResDownloader.IOWorker", "r = %s is not RequestFutureTask<?>", runnable.getClass().getSimpleName());
            return;
        }
        l lVar = (l) runnable;
        n nVar = this.f179379v;
        if (((ConcurrentHashMap) nVar.f179393b).containsKey(lVar.f179382d.a())) {
            lVar.cancel(false);
            return;
        }
        Map map = nVar.f179393b;
        k kVar = lVar.f179382d;
        ((ConcurrentHashMap) map).put(kVar.a(), lVar);
        ((ConcurrentHashMap) nVar.f179392a).remove(kVar.a());
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return runnable instanceof m ? new l(runnable, obj, ((m) runnable).f179389d) : super.newTaskFor(runnable, obj);
    }

    @Override // rd5.f
    public void t() {
        ((ConcurrentHashMap) this.f179379v.f179393b).clear();
        super.t();
    }
}
