package eg5;

import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class j implements Runnable {
    public j(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if ("true".equalsIgnoreCase(com.tencent.xweb.b.m().g("dis_refresh_plugin_cmd", "tools"))) {
            w3.f("XWebBroadcastListener", "onPluginCfgUpdated, dis_refresh_plugin_cmd false");
            return;
        }
        synchronized (com.tencent.xweb.c.class) {
            w3.f("CommandCfgPlugin", "resetCommandCfg, module: " + XWalkEnvironment.m(""));
            com.tencent.xweb.c.f204205d = null;
            com.tencent.xweb.c.z();
        }
    }
}
