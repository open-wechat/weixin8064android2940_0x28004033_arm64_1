package eg5;

import com.tencent.xweb.WebView;
import com.tencent.xweb.n0;
import gg5.u3;
import gg5.w3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class i implements Runnable {
    public i(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        u3.d();
        if ("true".equalsIgnoreCase(com.tencent.xweb.b.m().g("dis_refresh_main_cmd", "tools"))) {
            w3.f("XWebBroadcastListener", "onMainCfgUpdated, dis_refresh_main_cmd false");
            return;
        }
        synchronized (com.tencent.xweb.b.class) {
            w3.f("CommandCfg", "resetCommandCfg, module: " + XWalkEnvironment.m(""));
            com.tencent.xweb.b.f204201c = null;
            com.tencent.xweb.b.m();
        }
        List list = n0.f204330a;
        synchronized (n0.class) {
            n0.f204333d = false;
            n0.f204330a = new ArrayList();
            n0.f204331b = new ArrayList();
            n0.f204332c = new ArrayList();
            n0.b();
        }
        synchronized (h.class) {
            w3.f("XWebAutoUpdater", "resetAutoCheckUpdatePeriod, sEnableAutoCheckUpdate:" + h.f221253c + ", sAutoCheckUpdateWorkerStarted:" + h.f221252b);
            AtomicBoolean atomicBoolean = h.f221253c;
            if ((atomicBoolean != null && atomicBoolean.get()) && h.f221252b) {
                h.b();
            }
        }
        zf5.h hVarB = zf5.j.b(WebView.getCurrentModuleWebCoreType());
        if (hVarB != null) {
            hVarB.invokeRuntimeChannel(80036, new Object[0]);
        }
    }
}
