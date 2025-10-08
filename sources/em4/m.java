package em4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes6.dex */
public class m extends rd5.f {
    @Override // rd5.f
    public void b(Runnable runnable, Throwable th6) {
        j jVar;
        c cVar;
        if ((runnable instanceof j) && (cVar = (jVar = (j) runnable).f222145d) != null && cVar.f222122d != null) {
            d dVarA = d.a();
            String str = jVar.f222145d.f222122d.f222146a;
            ConcurrentHashMap concurrentHashMap = dVarA.f222136a;
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
            }
            m2.j("MicroMsg.Wepkg.WePkgThreadPoolExecutor", "remove download task", null);
        }
        m2.j("MicroMsg.Wepkg.WePkgThreadPoolExecutor", "afterExecute", null);
    }

    @Override // rd5.f
    public void c(Thread thread, Runnable runnable) {
        m2.j("MicroMsg.Wepkg.WePkgThreadPoolExecutor", "beforeExecute", null);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return runnable instanceof c ? new j(runnable, obj, (c) runnable) : super.newTaskFor(runnable, obj);
    }

    @Override // rd5.f
    public void t() {
        ConcurrentHashMap concurrentHashMap = d.a().f222136a;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        super.t();
    }
}
