package t33;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Hashtable;
import java.util.concurrent.ConcurrentLinkedQueue;
import rd5.t0;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f360607e;

    public n(p pVar, String str) {
        this.f360607e = pVar;
        this.f360606d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Runnable runnable;
        synchronized (this.f360607e.f360616f) {
            concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f360607e.f360616f).get(this.f360606d);
            concurrentLinkedQueue.size();
            runnable = (Runnable) concurrentLinkedQueue.peek();
        }
        if (runnable != null) {
            runnable.run();
            concurrentLinkedQueue.poll();
            if (concurrentLinkedQueue.size() > 0) {
                m2.j("MicroMsg.MagicBrushNetworkDownload", "lm: need execute more", null);
                p pVar = this.f360607e;
                String str = this.f360606d;
                pVar.getClass();
                ((t0) t0.f344539d).h(new n(pVar, str), "magicbrush_download_thread");
            }
        }
    }
}
