package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Hashtable;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f268724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f268725e;

    public c(f fVar, String str) {
        this.f268725e = fVar;
        this.f268724d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Runnable runnable;
        synchronized (this.f268725e.f268746i) {
            concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f268725e.f268746i).get(this.f268724d);
            concurrentLinkedQueue.size();
            runnable = (Runnable) concurrentLinkedQueue.peek();
        }
        if (runnable != null) {
            runnable.run();
            concurrentLinkedQueue.poll();
            if (concurrentLinkedQueue.size() > 0) {
                m2.j("MicroMsg.AppBrandNetworkDownload", "hy: need execute more", null);
                f fVar = this.f268725e;
                String str = this.f268724d;
                fVar.getClass();
                ot4.d.b(new c(fVar, str), "appbrand_download_thread");
            }
        }
    }
}
