package g81;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static WifiManager f236747a;

    public static WifiInfo a() {
        try {
            return (WifiInfo) ie0.a.j(f236747a, "com/tencent/mm/plugin/appbrand/jsapi/wifi/wifisdk/internal/WifiManagerInternalWrapper", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;", "android/net/wifi/WifiManager", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;");
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "getConnectionInfo", new Object[0]);
            return null;
        }
    }

    public static boolean b() {
        try {
            return f236747a.isWifiEnabled();
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "isWifiEnabled", new Object[0]);
            return false;
        }
    }

    public static boolean c() {
        try {
            return f236747a.saveConfiguration();
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "saveConfiguration", new Object[0]);
            return false;
        }
    }

    public static boolean d() {
        try {
            return ((Boolean) ie0.a.j(f236747a, "com/tencent/mm/plugin/appbrand/jsapi/wifi/wifisdk/internal/WifiManagerInternalWrapper", "startScan", "()Z", "android/net/wifi/WifiManager", "startScan", "()Z")).booleanValue();
        } catch (Throwable th6) {
            m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "startScan", new Object[0]);
            return false;
        }
    }
}
