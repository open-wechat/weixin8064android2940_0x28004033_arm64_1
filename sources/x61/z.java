package x61;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.SignalStrength;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 39;
    public static final String NAME = "getNetworkType";

    /* renamed from: g */
    public final AtomicBoolean f421009g = new AtomicBoolean(false);

    /* renamed from: h */
    public Method f421010h = null;

    /* renamed from: i */
    public volatile int f421011i = Integer.MAX_VALUE;

    /* renamed from: m */
    public final AtomicBoolean f421012m = new AtomicBoolean(false);

    /* renamed from: n */
    public final x f421013n = new x(this, null);

    public static y E(Context context) {
        ConnectivityManager connectivityManager;
        y yVar = y.Unknown;
        try {
            connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiGetNetworkType", e16, "", new Object[0]);
        }
        if (connectivityManager == null) {
            return yVar;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return y.Wifi;
            }
            if (activeNetworkInfo.getSubtype() != 2 && activeNetworkInfo.getSubtype() != 1 && activeNetworkInfo.getSubtype() != 4) {
                if (activeNetworkInfo.getSubtype() >= 5 && activeNetworkInfo.getSubtype() < 13) {
                    return y.Mobile_3g;
                }
                if (activeNetworkInfo.getSubtype() >= 13 && activeNetworkInfo.getSubtype() < 20) {
                    return y.Mobile_4g;
                }
                if (activeNetworkInfo.getSubtype() >= 20) {
                    return y.Mobile_5g;
                }
                return yVar;
            }
            return y.Mobile_2g;
        }
        return y.None;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public final void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean z16;
        HashMap map = new HashMap();
        y yVarF = F(lVar);
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("https.proxyHost");
        m2.j("MicroMsg.JsApiGetNetworkType", "invoke appId:%s, networkType:%s,httpProxyHost:%s,httpsProxyHost:%s", lVar.getAppId(), yVarF, property, property2);
        map.put("networkType", yVarF.f421008d);
        if (x8.K0(property) && x8.K0(property2)) {
            map.put("hasSystemProxy", Boolean.FALSE);
        } else {
            map.put("hasSystemProxy", Boolean.TRUE);
        }
        Map mapD = D();
        if (mapD != null) {
            map.putAll(mapD);
        }
        switch (yVarF) {
            case None:
            case Unknown:
                lVar.a(i16, r("ok", map));
                return;
            case Mobile_2g:
            case Mobile_3g:
            case Mobile_4g:
            case Mobile_5g:
                s sVar = new s(this, map, lVar, i16);
                if (!this.f421012m.getAndSet(true)) {
                    ((rd5.t0) rd5.t0.f344539d).B(new u(this, lVar));
                }
                x xVar = this.f421013n;
                synchronized (xVar) {
                    z16 = xVar.f420997b;
                }
                if (z16) {
                    sVar.a(this.f421011i);
                    return;
                }
                x xVar2 = this.f421013n;
                synchronized (xVar2) {
                    if (xVar2.f420998c == null) {
                        xVar2.f420998c = new ArrayList();
                    }
                    xVar2.f420998c.add(sVar);
                }
                return;
            case Wifi:
                t tVar = new t(this, map, lVar, i16);
                if (w4.y(a3.f181960a)) {
                    tVar.a(com.tencent.mm.sdk.platformtools.v0.f182545a.h());
                    return;
                } else {
                    m2.s("MicroMsg.JsApiGetNetworkType", "getWifiSignalStrength, getConnectionInfo is invalid", null);
                    tVar.a(Integer.MAX_VALUE);
                    return;
                }
            default:
                return;
        }
    }

    public final int C(SignalStrength signalStrength) {
        int cdmaDbm;
        if (signalStrength.isGsm()) {
            int gsmSignalStrength = signalStrength.getGsmSignalStrength();
            cdmaDbm = -1;
            if (gsmSignalStrength == 99) {
                gsmSignalStrength = -1;
            }
            if (gsmSignalStrength != -1) {
                cdmaDbm = (gsmSignalStrength * 2) - 113;
            }
        } else {
            cdmaDbm = signalStrength.getCdmaDbm();
        }
        m2.j("MicroMsg.JsApiGetNetworkType", "getDbmFallback, dBm: " + cdmaDbm, null);
        return cdmaDbm;
    }

    public Map D() {
        return null;
    }

    public y F(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return E(lVar.getF139119d());
    }
}
