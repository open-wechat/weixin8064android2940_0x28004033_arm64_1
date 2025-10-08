package f81;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g81.s;
import g81.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class l {

    /* renamed from: a */
    public static boolean f227194a;

    /* renamed from: b */
    public static WeakReference f227195b;

    /* renamed from: c */
    public static h f227196c;

    /* renamed from: d */
    public static f f227197d;

    /* renamed from: e */
    public static Context f227198e;

    /* renamed from: f */
    public static BroadcastReceiver f227199f;

    /* renamed from: g */
    public static volatile g f227200g;

    public static i a(boolean z16) {
        List<ScanResult> list;
        String bssid;
        String strB;
        int i16;
        i iVar = new i();
        f227196c = null;
        if (f227194a && s.b()) {
            if (z16) {
                s.d();
            }
            try {
                list = (List) ie0.a.j(s.f236747a, "com/tencent/mm/plugin/appbrand/jsapi/wifi/wifisdk/internal/WifiManagerInternalWrapper", "getScanResults", "()Ljava/util/List;", "android/net/wifi/WifiManager", "getScanResults", "()Ljava/util/List;");
            } catch (Throwable th6) {
                m2.n("MicroMsg.WifiManagerInternalWrapper", th6, "getScanResults", new Object[0]);
                list = null;
            }
            iVar.f227193b = new ArrayList();
            iVar.f227192a = "ok";
            if (list != null) {
                list.size();
                WifiInfo wifiInfoA = s.a();
                if (wifiInfoA == null || TextUtils.isEmpty(wifiInfoA.getSSID())) {
                    bssid = null;
                    strB = null;
                } else {
                    strB = t.b(wifiInfoA.getSSID());
                    bssid = wifiInfoA.getBSSID();
                    boolean z17 = x8.f182599a;
                    if (bssid == null) {
                        bssid = "";
                    }
                }
                for (ScanResult scanResult : list) {
                    if (scanResult != null) {
                        String str = scanResult.capabilities;
                        char c16 = str == null ? '\uffff' : str.contains("WEP") ? (char) 1 : scanResult.capabilities.contains("PSK") ? (char) 2 : scanResult.capabilities.contains("EAP") ? (char) 3 : (char) 0;
                        h hVar = new h();
                        hVar.f227187a = t.b(scanResult.SSID);
                        String str2 = scanResult.BSSID;
                        boolean z18 = x8.f182599a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        hVar.f227188b = str2;
                        int i17 = scanResult.level;
                        if (i17 <= -100) {
                            i16 = 0;
                        } else {
                            i16 = 99;
                            if (i17 < -55) {
                                i16 = (int) (((i17 + 100) * 99) / 45.0f);
                            }
                        }
                        hVar.f227189c = Integer.valueOf(i16);
                        hVar.f227190d = Boolean.valueOf(c16 == 2);
                        hVar.f227191e = Integer.valueOf(scanResult.frequency);
                        if (strB != null && bssid != null && hVar.f227187a.compareTo(strB) == 0 && hVar.f227188b.compareTo(bssid) == 0) {
                            f227196c = hVar;
                        }
                        if (c16 == 0 || c16 == 2) {
                            ((ArrayList) iVar.f227193b).add(hVar);
                        }
                    }
                }
                m2.j("MicroMsg.WiFiManagerWrapper", "[getWifiList] mCurrentWiFi: " + f227196c, null);
            } else {
                m2.e("MicroMsg.WiFiManagerWrapper", "wifiList is null", null);
            }
        } else if (f227194a) {
            iVar.f227192a = "wifi is disable";
        } else {
            iVar.f227192a = "sdk not init";
        }
        return iVar;
    }

    public static void b(Context context) {
        if (f227194a || context == null) {
            return;
        }
        f227198e = a3.f181960a;
        m2.j("MicroMsg.WiFiManagerWrapper", "initSdk, register WifiScanResultBroadcastReceiver", null);
        if (f227199f == null) {
            f227199f = new k(null);
        }
        f227198e.registerReceiver(f227199f, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
        WifiManager wifiManager = (WifiManager) f227198e.getSystemService("wifi");
        if (wifiManager != null) {
            s.f236747a = wifiManager;
            f227194a = true;
        }
    }
}
