package g81;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiConfiguration;
import android.os.Build;
import android.os.Handler;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final f81.f f236688a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f236689b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f236690c;

    /* renamed from: h, reason: collision with root package name */
    public final ConnectivityManager f236695h;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f236699l;

    /* renamed from: d, reason: collision with root package name */
    public d f236691d = null;

    /* renamed from: e, reason: collision with root package name */
    public WifiConfiguration f236692e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f236693f = false;

    /* renamed from: g, reason: collision with root package name */
    public BroadcastReceiver f236694g = null;

    /* renamed from: i, reason: collision with root package name */
    public int f236696i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f236697j = 13000;

    /* renamed from: k, reason: collision with root package name */
    public boolean f236698k = false;

    public e(f81.f fVar, Context context, boolean z16) {
        this.f236690c = null;
        this.f236688a = fVar;
        this.f236689b = context;
        try {
            this.f236695h = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        } catch (Exception e16) {
            m2.n("MicroMsg.WiFiConnector", e16, "can not retrieve ConnectivityManager", new Object[0]);
        }
        this.f236690c = new a(this, context.getMainLooper());
        if (!z16 || this.f236689b.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) {
            this.f236699l = false;
        } else {
            this.f236699l = true;
        }
    }

    public void a(String str) {
        WifiConfiguration wifiConfiguration = this.f236692e;
        if (wifiConfiguration != null) {
            f.a(wifiConfiguration.networkId);
            b(false, str);
            m2.j("MicroMsg.wifi_event", "cancelConnect, " + t.b(this.f236692e.SSID) + " networkId:" + this.f236692e.networkId, null);
            m2.j("MicroMsg.WiFiConnector", "cancelConnect", null);
        }
    }

    public final void b(boolean z16, String str) {
        WifiConfiguration wifiConfiguration;
        f51.d dVar;
        String str2;
        m2.j("MicroMsg.WiFiConnector", "finishConnectTask success:" + z16, null);
        int i16 = this.f236696i;
        if (i16 == 3 || i16 == 2) {
            return;
        }
        f81.f fVar = this.f236688a;
        if (fVar != null) {
            String str3 = z16 ? "ok" : str;
            e81.a aVar = (e81.a) fVar;
            f81.l.f227197d = null;
            boolean zEquals = str3.equals("ok");
            Context context = aVar.f219727b;
            int i17 = aVar.f219729d;
            e81.e eVar = aVar.f219730e;
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = aVar.f219728c;
            if (zEquals) {
                if (this.f236699l) {
                    m2.j("MicroMsg.JsApiConnectWifi", "[IConnectWiFiCallback] connect success, refresh ConnectivityCompat cache", null);
                    i0 i0Var = v0.f182545a;
                    i0Var.b();
                    i0Var.g(true);
                }
                f81.h hVarA = f81.e.f227186a.a(aVar.f219726a);
                m2.j("MicroMsg.JsApiConnectWifi", "[IConnectWiFiCallback]currentWifi:%s", hVarA);
                if (hVarA == null || !hVarA.a()) {
                    m2.e("MicroMsg.JsApiConnectWifi", "[IConnectWiFiCallback]currentWIfi is null or invalid", null);
                    HashMap map = new HashMap();
                    Pair pairC = e81.e.C(eVar, context, lVar, map);
                    if (pairC == null) {
                        pairC = hVarA == null ? new Pair("fail:can't gain current wifi", f51.c.f225935y) : new Pair("fail:current connected wifi is invalid", f51.c.f225936z);
                    }
                    lVar.a(i17, eVar.p((String) pairC.first, (f51.d) pairC.second, map));
                } else {
                    try {
                        HashMap map2 = new HashMap();
                        map2.put("wifi", hVarA.b());
                        map2.put("errCode", 0);
                        eVar.getClass();
                        String str4 = z.f182616a;
                        map2.put("errno", 0);
                        lVar.a(i17, eVar.t("ok", map2));
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.JsApiConnectWifi", "IConnectWiFiCallback is error", null);
                        m2.n("MicroMsg.JsApiConnectWifi", e16, "", new Object[0]);
                        HashMap map3 = new HashMap();
                        map3.put("errCode", 12010);
                        eVar.getClass();
                        String str5 = z.f182616a;
                        map3.put("errno", 4);
                        lVar.a(i17, eVar.t("fail:parse json err", map3));
                    }
                }
            } else {
                HashMap map4 = new HashMap();
                if (str3.equals("duplicated request")) {
                    map4.put("errCode", 12004);
                    dVar = f51.c.B;
                    str2 = "fail:duplicated request";
                } else if (str3.equals("password error")) {
                    map4.put("errCode", 12002);
                    dVar = f51.c.C;
                    str2 = "fail:password error";
                } else if (str3.equals("wifi config may be expired")) {
                    map4.put("errCode", 12013);
                    dVar = f51.c.D;
                    str2 = "fail:wifi config may be expired";
                } else if (str3.equals("fail to connect wifi:time out")) {
                    map4.put("errCode", 12003);
                    dVar = f51.c.E;
                    str2 = "fail:fail to connect wifi:time out";
                } else if (str3.equals("user denied")) {
                    map4.put("errCode", 12007);
                    dVar = f51.c.F;
                    str2 = "fail:user denied";
                } else if (str3.equals("wifi config already exists")) {
                    map4.put("errCode", 12015);
                    dVar = f51.c.G;
                    str2 = "fail:wifi config already exist";
                } else {
                    Pair pairC2 = e81.e.C(eVar, context, lVar, map4);
                    if (pairC2 != null) {
                        f51.d dVar2 = (f51.d) pairC2.second;
                        str2 = (String) pairC2.first;
                        dVar = dVar2;
                    } else {
                        dVar = f51.c.A;
                        str2 = "fail:unknown error";
                    }
                }
                m2.e("MicroMsg.JsApiConnectWifi", "[IConnectWiFiCallback]errCode:%d, errMsg:%s", map4.get("errCode"), str2);
                lVar.a(i17, eVar.p(str2, dVar, map4));
            }
        }
        this.f236690c.removeMessages(1);
        if (this.f236693f) {
            this.f236689b.unregisterReceiver(this.f236694g);
            this.f236693f = false;
            m2.j("MicroMsg.WiFiConnector", "stopMonitorWiFiEvent", null);
        }
        c(z16 ? 2 : 3);
        if (z16 || (wifiConfiguration = this.f236692e) == null) {
            return;
        }
        f.a(wifiConfiguration.networkId);
    }

    public final void c(int i16) {
        if (this.f236696i != i16) {
            this.f236696i = i16;
            m2.j("MicroMsg.WiFiConnector", "switchState:".concat(i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? "UnknowState" : "STATE_FAIL" : "STATE_CONNECTED" : "STATE_CONNECTING" : "STATE_NONE"), null);
        }
    }
}
