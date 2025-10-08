package gh4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class d implements Runnable {
    public d() {
        m2.j("MicroMsg.WearBaseWorkerTask", "Create %s", b());
    }

    public abstract void a();

    public abstract String b();

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            a();
        } catch (Exception e16) {
            m2.n("MicroMsg.WearBaseWorkerTask", e16, "run task %s occur exception: %s", b(), e16.getMessage());
        }
        m2.j("MicroMsg.WearBaseWorkerTask", "execute %s | use time %d", b(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
