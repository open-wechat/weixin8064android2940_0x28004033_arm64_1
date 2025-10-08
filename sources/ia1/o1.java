package ia1;

import android.net.nsd.NsdManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public enum o1 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final Map f268803d = new ConcurrentHashMap();

    o1() {
    }

    public void a(m1 m1Var) {
        synchronized (this.f268803d) {
            if (((ConcurrentHashMap) this.f268803d).containsKey(m1Var)) {
                try {
                    ((NsdManager) a3.f181960a.getSystemService("servicediscovery")).stopServiceDiscovery((NsdManager.DiscoveryListener) ((ConcurrentHashMap) this.f268803d).get(m1Var));
                } catch (Throwable th6) {
                    m2.n("MicroMsg.LocalServiceMgr", th6, "Throwable: stopScanServices", new Object[0]);
                }
                ((ConcurrentHashMap) this.f268803d).remove(m1Var);
            }
        }
    }
}
