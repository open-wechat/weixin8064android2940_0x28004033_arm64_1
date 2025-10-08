package u51;

import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f370040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f370041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f370042f;

    public r(s sVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f370042f = sVar;
        this.f370040d = lVar;
        this.f370041e = i16;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f370040d;
        boolean zB = ue.u.b(lVar.getContext(), lVar, "android.permission.ACCESS_FINE_LOCATION");
        int i16 = this.f370041e;
        s sVar = this.f370042f;
        if (!zB) {
            lVar.a(i16, sVar.o("fail:may be not obtain GPS Perrmission"));
            m2.e("MicroMsg.JsApiGetIPAddress", "wifiInfo is empty, may be not obtain GPS Perrmission", null);
            return;
        }
        Context context = lVar.getContext();
        sVar.getClass();
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        String str = "";
        if (wifiManager != null) {
            try {
                int ipAddress = ((WifiInfo) ie0.a.j(wifiManager, "com/tencent/mm/plugin/appbrand/jsapi/network/JsApiGetIPAddress", "getLocalIPAddress", "(Landroid/content/Context;)Ljava/lang/String;", "android/net/wifi/WifiManager", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;")).getIpAddress();
                String strH = ia1.j0.h(ipAddress);
                DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
                m2.j("MicroMsg.JsApiGetIPAddress", "ip:%d,Ipv4Address:%s,newmask:%s", Integer.valueOf(ipAddress), strH, dhcpInfo != null ? ia1.j0.h(dhcpInfo.netmask) : "");
                str = strH;
            } catch (Exception e16) {
                m2.n("MicroMsg.JsApiGetIPAddress", e16, "lm:getLocalIPAddress failed", new Object[0]);
            }
        }
        String strC = ia1.j0.c(ia1.j0.e(str));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        m2.j("MicroMsg.JsApiGetIPAddress", "localip:%s,netmask:%s,cost:%d", str, strC, Long.valueOf(jElapsedRealtime2));
        HashMap map = new HashMap();
        map.put("localip", str);
        map.put("netmask", strC);
        map.put("cost", Long.valueOf(jElapsedRealtime2));
        lVar.a(i16, sVar.r("ok", map));
    }
}
