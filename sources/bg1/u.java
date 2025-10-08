package bg1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class u implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedBlockingQueue f15473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f15474e;

    public u(e eVar, LinkedBlockingQueue linkedBlockingQueue) {
        this.f15474e = eVar;
        this.f15473d = linkedBlockingQueue;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "startSendRequestSessionResponse.onNotifyWorker";
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar;
        LinkedBlockingQueue linkedBlockingQueue = this.f15473d;
        while (true) {
            e eVar = this.f15474e;
            if (eVar.f15427p || e.X) {
                return;
            }
            try {
                wVar = (w) linkedBlockingQueue.poll(500L, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
                wVar = null;
            }
            linkedBlockingQueue.size();
            if (wVar != null) {
                eVar.a(wVar.f15476a, wVar.f15478c, wVar.f15479d, wVar.f15477b);
            }
        }
    }
}
