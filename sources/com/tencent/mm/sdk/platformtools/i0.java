package com.tencent.mm.sdk.platformtools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class i0 {
    public i0(kotlin.jvm.internal.i iVar) {
    }

    public final t0 a(Context context, WifiManager wifiManager) {
        WifiInfo wifiInfo;
        try {
            if ((context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) && (wifiInfo = (WifiInfo) ie0.a.j(wifiManager, "com/tencent/mm/sdk/platformtools/ConnectivityCompat$Companion", "acquireWiFiInfo27", "(Landroid/content/Context;Landroid/net/wifi/WifiManager;)Lcom/tencent/mm/sdk/platformtools/ConnectivityCompat$WiFiInfo;", "android/net/wifi/WifiManager", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;")) != null) {
                return new t0(wifiInfo);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ConnectivityCompat", th6, "get wifi info failed directly", new Object[0]);
        }
        try {
            List list = (List) ie0.a.j(wifiManager, "com/tencent/mm/sdk/platformtools/ConnectivityCompat$Companion", "acquireWiFiInfo27", "(Landroid/content/Context;Landroid/net/wifi/WifiManager;)Lcom/tencent/mm/sdk/platformtools/ConnectivityCompat$WiFiInfo;", "android/net/wifi/WifiManager", "getConfiguredNetworks", "()Ljava/util/List;");
            kotlin.jvm.internal.o.f(list, "getConfiguredNetworks(...)");
            WifiInfo wifiInfo2 = (WifiInfo) ie0.a.j(wifiManager, "com/tencent/mm/sdk/platformtools/ConnectivityCompat$Companion", "acquireWiFiInfo27", "(Landroid/content/Context;Landroid/net/wifi/WifiManager;)Lcom/tencent/mm/sdk/platformtools/ConnectivityCompat$WiFiInfo;", "android/net/wifi/WifiManager", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((WifiConfiguration) it.next()).networkId == wifiInfo2.getNetworkId()) {
                    return new t0(wifiInfo2);
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.ConnectivityCompat", th7, "get wifi info failed from configurations", new Object[0]);
        }
        return new t0(null);
    }

    public final void b() {
        r4.H("connectivity_compat").putLong("wifi_info_update_timestamp", System.currentTimeMillis());
    }

    public final synchronized int c() {
        try {
            if (w4.y(a3.f181960a)) {
                return Math.abs(h());
            }
            if (!v0.f182547c) {
                m2.e("MicroMsg.ConnectivityCompat", "getStrength phone Listener has not been inited", null);
            }
            j0 j0Var = v0.f182549e;
            boolean z16 = true;
            if (j0Var.f182289a != 1) {
                z16 = false;
            }
            return Math.abs(Math.abs(z16 ? j0Var.f182291c : (j0Var.f182290b * 2) - 113));
        } catch (Exception e16) {
            m2.n("MicroMsg.ConnectivityCompat", e16, "", new Object[0]);
            return 0;
        }
    }

    public final String d(boolean z16) {
        String strF = f(z16);
        if (kotlin.jvm.internal.o.b(strF, "02:00:00:00:00:00")) {
            return "";
        }
        Locale ENGLISH = Locale.ENGLISH;
        kotlin.jvm.internal.o.f(ENGLISH, "ENGLISH");
        String lowerCase = strF.toLowerCase(ENGLISH);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final String e(boolean z16) {
        String strJ = j(z16);
        if (x8.K0(strJ) || kotlin.jvm.internal.o.b(strJ, "<unknown ssid>")) {
            return "";
        }
        if (wk5.i0.w(strJ, "\"", false) && wk5.i0.l(strJ, "\"", false)) {
            strJ = strJ.substring(1, strJ.length() - 1);
            kotlin.jvm.internal.o.f(strJ, "substring(...)");
        }
        return strJ;
    }

    public final String f(boolean z16) {
        String str;
        if (!z16) {
            return (String) ((oh5.n) t0.f182495f.a().f182499c).getValue();
        }
        String strT = r4.H("connectivity_compat").t("connectivity_compat_key_wifi_ssid", "<unknown ssid>");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        if (strT.equals("<unknown ssid>")) {
            return "02:00:00:00:00:00";
        }
        String strT2 = r4.H("connectivity_compat").t("connectivity_compat_key_wifi_bssid" + strT.hashCode(), null);
        return (strT2 == null || (str = m0.f182325c.a(strT2).f182326a) == null) ? "02:00:00:00:00:00" : str;
    }

    public final int g(boolean z16) {
        return ((Number) ((oh5.n) t0.f182495f.a().f182501e).getValue()).intValue();
    }

    public final int h() {
        return r4.H("connectivity_compat").n("connectivity_compat_key_wifi_rssi", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004d A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:53:0x002d, B:55:0x0031, B:61:0x0040, B:66:0x004d, B:68:0x0086, B:69:0x008a, B:71:0x0090, B:72:0x00bc), top: B:84:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List i(boolean r19) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.i0.i(boolean):java.util.List");
    }

    public final String j(boolean z16) {
        if (!z16) {
            return (String) ((oh5.n) t0.f182495f.a().f182500d).getValue();
        }
        String strT = r4.H("connectivity_compat").t("connectivity_compat_key_wifi_ssid", "<unknown ssid>");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        return strT;
    }

    public final void k() {
        if (v0.f182547c) {
            return;
        }
        v0.f182547c = true;
        Object systemService = a3.f181960a.getSystemService("phone");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        g0 g0Var = new g0(telephonyManager.getPhoneType());
        if (!eo.h.a(31)) {
            f0 f0Var = new f0();
            f0Var.f182060a = g0Var;
            telephonyManager.registerTelephonyCallback(Executors.newSingleThreadExecutor(), f0Var);
            return;
        }
        oh5.g gVar = v0.f182550f;
        ((e0) ((oh5.n) gVar).getValue()).f182039a = g0Var;
        e0 e0Var = (e0) ((oh5.n) gVar).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(256);
        arrayList.add(e0Var);
        Collections.reverse(arrayList);
        ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/ConnectivityCompat$Companion", "initSignalStrengthListener", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
        telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(telephonyManager, "com/tencent/mm/sdk/platformtools/ConnectivityCompat$Companion", "initSignalStrengthListener", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.sdk.platformtools.ConnectivityCompat$Receiver] */
    public final void l() {
        m2.j("MicroMsg.ConnectivityCompat", "registerReceiver", null);
        v0.f182548d = new k0();
        Object systemService = a3.f181960a.getSystemService("connectivity");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().removeCapability(14).build();
        k0 k0Var = v0.f182548d;
        kotlin.jvm.internal.o.d(k0Var);
        ((ConnectivityManager) systemService).registerNetworkCallback(networkRequestBuild, k0Var);
        if (v0.f182546b == null) {
            v0.f182546b = new BroadcastReceiver() { // from class: com.tencent.mm.sdk.platformtools.ConnectivityCompat$Receiver
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent != null ? intent.getAction() : null;
                    if (action != null) {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -1172645946) {
                            if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                                m2.j("MicroMsg.ConnectivityCompat", "connectivity action updated", null);
                                v0.f182545a.b();
                                return;
                            }
                            return;
                        }
                        if (iHashCode != -385684331) {
                            if (iHashCode == 1878357501 && action.equals("android.net.wifi.SCAN_RESULTS")) {
                                m2.j("MicroMsg.ConnectivityCompat", "scan results available, invalid last get time", null);
                                r4.H("connectivity_compat").putInt("connectivity_compat_key_wifi_last_get_time", 0);
                                r4.H("connectivity_compat").putLong("wifi_scan_result_update_timestamp", System.currentTimeMillis());
                                return;
                            }
                            return;
                        }
                        if (action.equals("android.net.wifi.RSSI_CHANGED")) {
                            int intExtra = intent.getIntExtra("newRssi", 0);
                            m2.j("MicroMsg.ConnectivityCompat", "new rssi available, rssi: " + intExtra, null);
                            r4.H("connectivity_compat").x("connectivity_compat_key_wifi_rssi", intExtra);
                            i0 i0Var = v0.f182545a;
                        }
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            a3.f181960a.registerReceiver(v0.f182546b, intentFilter);
        } else {
            m2.s("MicroMsg.ConnectivityCompat", "connectivity compat receiver has been registered, check " + c4.a(), null);
        }
        r4.H("connectivity_compat").x("connectivity_compat_key_wifi_rssi", 0);
    }

    public final void m() {
        m2.j("MicroMsg.ConnectivityCompat", "unregisterReceiver", null);
        ConnectivityCompat$Receiver connectivityCompat$Receiver = v0.f182546b;
        if (connectivityCompat$Receiver != null) {
            a3.f181960a.unregisterReceiver(connectivityCompat$Receiver);
            m2.j("MicroMsg.ConnectivityCompat", "unregister connectivity receiver", null);
        }
        if (v0.f182548d != null) {
            Object systemService = a3.f181960a.getSystemService("connectivity");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            k0 k0Var = v0.f182548d;
            kotlin.jvm.internal.o.d(k0Var);
            ((ConnectivityManager) systemService).unregisterNetworkCallback(k0Var);
            m2.j("MicroMsg.ConnectivityCompat", "unregister network callback(api >= 24)", null);
        }
    }
}
