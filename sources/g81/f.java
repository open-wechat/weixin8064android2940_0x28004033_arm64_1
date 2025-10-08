package g81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class f {
    public static boolean a(int i16) {
        boolean zRemoveNetwork;
        boolean zDisableNetwork;
        try {
            zRemoveNetwork = s.f236747a.removeNetwork(i16);
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "removeNetwork", new Object[0]);
            zRemoveNetwork = false;
        }
        if (!zRemoveNetwork) {
            try {
                zDisableNetwork = s.f236747a.disableNetwork(i16);
            } catch (Throwable th7) {
                m2.n("MicroMsg.WifiManagerInternalWrapper", th7, "disableNetwork", new Object[0]);
                zDisableNetwork = false;
            }
            if (!zDisableNetwork) {
                return false;
            }
        }
        s.c();
        return true;
    }

    public static List b() {
        try {
            return (List) ie0.a.j(s.f236747a, "com/tencent/mm/plugin/appbrand/jsapi/wifi/wifisdk/internal/WifiManagerInternalWrapper", "getConfiguredNetworks", "()Ljava/util/List;", "android/net/wifi/WifiManager", "getConfiguredNetworks", "()Ljava/util/List;");
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "getConfiguredNetworks", new Object[0]);
            return null;
        }
    }
}
