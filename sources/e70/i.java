package e70;

import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class i implements Runnable {
    public i(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.PluginPerformance", "onLowMemory -> dump memory", null);
        m2.j("MicroMsg.PluginPerformance", "[onLowMemory] %s", b0.A.g());
    }
}
