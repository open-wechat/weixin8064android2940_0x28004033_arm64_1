package f81;

import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g81.s;
import g81.t;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a */
    public static final e f227186a = new e();

    public final h a(boolean z16) {
        int i16;
        m2.j("MicroMsg.AppBrand.GetCurrentWiFiLogic", "get, preventScanWifi: true, acceptIncompleteWiFiItem: " + z16, null);
        WifiInfo wifiInfoA = s.a();
        if (wifiInfoA == null) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.GetCurrentWiFiLogic", "getIncompleteWiFiItem, wifiInfo.ssid: " + wifiInfoA.getSSID() + ", wifiInfo.bssid: " + wifiInfoA.getBSSID(), null);
        h hVar = new h();
        hVar.f227187a = t.b(wifiInfoA.getSSID());
        String bssid = wifiInfoA.getBSSID();
        hVar.f227188b = bssid;
        if (o.b(bssid, wifiInfoA.getBSSID())) {
            m2.j("MicroMsg.AppBrand.GetCurrentWiFiLogic", "fillBestEffort, connectionInfo got", null);
            int rssi = wifiInfoA.getRssi();
            if (rssi <= -100) {
                i16 = 0;
            } else {
                i16 = 99;
                if (rssi < -55) {
                    i16 = (int) (((rssi - (-100)) * 99) / 45.0f);
                }
            }
            hVar.f227189c = Integer.valueOf(i16);
            hVar.f227191e = Integer.valueOf(wifiInfoA.getFrequency());
        }
        String str = hVar.f227188b;
        List<WifiConfiguration> listB = g81.f.b();
        if (listB != null) {
            for (WifiConfiguration wifiConfiguration : listB) {
                if (Objects.equals(wifiConfiguration.BSSID, str)) {
                    break;
                }
            }
            wifiConfiguration = null;
        } else {
            wifiConfiguration = null;
        }
        if (wifiConfiguration != null) {
            m2.j("MicroMsg.AppBrand.GetCurrentWiFiLogic", "fillBestEffort, wifiConfig not null", null);
            hVar.f227190d = Boolean.valueOf(2 == t.a(wifiConfiguration));
        }
        m2.j("MicroMsg.AppBrand.GetCurrentWiFiLogic", "fillBestEffort, signalStrength: " + hVar.f227189c + ", frequency: " + hVar.f227191e + ", security: " + hVar.f227190d, null);
        return hVar;
    }
}
