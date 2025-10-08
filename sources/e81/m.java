package e81;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class m extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 314;
    public static final String NAME = "startWifi";

    /* renamed from: g, reason: collision with root package name */
    public static boolean f219747g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiStartWifi", "invoke startWifi", null);
        Context contextA = com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(lVar.getContext());
        f81.l.b(contextA);
        if (!f219747g) {
            m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "enable", null);
            if (f81.d.f227184a) {
                m2.j("MicroMsg.AppBrand.ConnectWifiEvents", "enable, already enabled", null);
            } else {
                Context contextA2 = com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(contextA);
                f81.d.f227184a = true;
                if (f81.d.f227185b == null) {
                    f81.b bVar = new f81.b();
                    f81.d.f227185b = bVar;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                    intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    intentFilter.setPriority(Integer.MAX_VALUE);
                    contextA2.registerReceiver(bVar, intentFilter);
                    ConnectivityManager connectivityManager = (ConnectivityManager) contextA2.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "enable, connectivityManager is null", null);
                    } else {
                        try {
                            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().removeCapability(14).build(), bVar.f227182a);
                        } catch (Exception e16) {
                            m2.n("MicroMsg.AppBrand.ConnectWifiEvents", e16, "registerNetworkCallback failure", new Object[0]);
                        }
                    }
                } else {
                    m2.s("MicroMsg.AppBrand.ConnectWifiEvents", "enable, receiver is not null", null);
                }
            }
            f81.d.a(new k(this, lVar));
            f219747g = true;
        }
        x0.a(lVar.getAppId(), new l(this, contextA, lVar));
        HashMap map = new HashMap();
        map.put("errCode", 0);
        String str = z.f182616a;
        map.put("errno", 0);
        lVar.a(i16, t("ok", map));
    }
}
