package bv4;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ServiceManager", "[+] Notify task for delayed ASYNC preload FeatureServices triggered.", null);
        if (n0.g()) {
            try {
                Handler handler = n0.f18410m;
                handler.removeCallbacks(n0.f18414q);
                m2.j("MicroMsg.ServiceManager", "[+] Notify ASYNC preload FeatureServices was actually executed.", null);
                n0.e(true, false);
                handler.removeCallbacks(n0.f18413p);
            } catch (Throwable th6) {
                n0.f18410m.removeCallbacks(n0.f18413p);
                throw th6;
            }
        }
    }
}
