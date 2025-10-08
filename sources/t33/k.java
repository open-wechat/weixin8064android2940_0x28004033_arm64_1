package t33;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Hashtable;
import java.util.concurrent.ConcurrentLinkedQueue;
import rd5.t0;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f360597e;

    public k(m mVar, String str) {
        this.f360597e = mVar;
        this.f360596d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        d dVar;
        synchronized (this.f360597e.f360604d) {
            concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f360597e.f360604d).get(this.f360596d);
            concurrentLinkedQueue.size();
            dVar = (d) concurrentLinkedQueue.peek();
        }
        if (dVar != null) {
            dVar.execute(new Void[0]);
            concurrentLinkedQueue.poll();
            if (concurrentLinkedQueue.size() > 0) {
                m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "lm: need execute more", null);
                m mVar = this.f360597e;
                String str = this.f360596d;
                mVar.getClass();
                ((t0) t0.f344539d).h(new k(mVar, str), "magicbrush_cdndownload_thread");
            }
        }
    }
}
