package bv4;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class c0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m2.s("MicroMsg.ServiceManager", "[!] Watchdog task for delayed ASYNC preload FeatureServices triggered.", null);
        if (n0.g()) {
            m2.s("MicroMsg.ServiceManager", "[!] Watchdog task for delayed ASYNC preload FeatureServices actually post notify task.", null);
            Handler handler = n0.f18410m;
            Runnable runnable = n0.f18413p;
            handler.removeCallbacks(runnable);
            handler.postAtFrontOfQueue(runnable);
            n0.f18398a.unregisterActivityLifecycleCallbacks(n0.f18415r);
            handler.removeCallbacks(n0.f18414q);
        }
    }
}
