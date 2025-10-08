package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r extends h {
    public static final int CTRL_INDEX = 352;
    public static final String NAME = "startHCE";

    /* renamed from: h, reason: collision with root package name */
    public final Class f77549h;

    /* renamed from: p, reason: collision with root package name */
    public JSONObject f77554p;

    /* renamed from: q, reason: collision with root package name */
    public int f77555q;

    /* renamed from: s, reason: collision with root package name */
    public Future f77557s;

    /* renamed from: v, reason: collision with root package name */
    public final ResultReceiver f77560v;

    /* renamed from: i, reason: collision with root package name */
    public Activity f77550i = null;

    /* renamed from: m, reason: collision with root package name */
    public Application.ActivityLifecycleCallbacks f77551m = null;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.l f77552n = null;

    /* renamed from: o, reason: collision with root package name */
    public int f77553o = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f77556r = -1;

    /* renamed from: t, reason: collision with root package name */
    public final Object f77558t = new Object();

    /* renamed from: u, reason: collision with root package name */
    public boolean f77559u = false;

    public r(Class cls) {
        final Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
        this.f77560v = new ResultReceiver(handlerCreateFreeHandler) { // from class: com.tencent.mm.plugin.appbrand.jsapi.nfc.JsApiNFCStartHCE$6
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                boolean z16;
                boolean z17;
                m2.j("MicroMsg.JsApiNFCStartHCE", "mHCEServiceResultReceiver resultCode: %d", Integer.valueOf(i16));
                if (bundle == null || i16 != 10002) {
                    return;
                }
                int i17 = bundle.getInt("key_event_type", -1);
                String string = bundle.getString("key_appid");
                int i18 = bundle.getInt("errCode", -1);
                String string2 = bundle.getString("errMsg");
                m2.j("MicroMsg.JsApiNFCStartHCE", "mHCEServiceResultReceiver onReceiveResult eventType: %d, appId: %s", Integer.valueOf(i17), string);
                if (i17 != 12) {
                    if (i17 == 31 || i17 == 41) {
                        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77526d.f77552n;
                        a aVar = a.f77527i;
                        synchronized (a.class) {
                            m2.j("MicroMsg.EventOnHCEMessageReceived", "EventOnHCEMessageReceived dispatch appId: %s, eventType: %d", lVar.getAppId(), Integer.valueOf(i17));
                            if (i17 == 31) {
                                String string3 = bundle.getString("key_apdu_command");
                                HashMap map = new HashMap();
                                map.put("messageType", 1);
                                map.put("data", string3);
                                a aVar2 = a.f77527i;
                                aVar2.p(lVar);
                                aVar2.t(map);
                                aVar2.m();
                            } else if (i17 == 41) {
                                HashMap map2 = new HashMap();
                                map2.put("messageType", 2);
                                map2.put(TPReportKeys.PlayerStep.PLAYER_REASON, Integer.valueOf(bundle.getInt("key_on_deactivated_reason")));
                                a aVar3 = a.f77527i;
                                aVar3.p(lVar);
                                aVar3.t(map2);
                                aVar3.m();
                            }
                        }
                        return;
                    }
                    return;
                }
                r rVar = this.f77526d;
                synchronized (rVar.f77558t) {
                    z16 = rVar.f77559u;
                    if (!z16) {
                        rVar.f77559u = true;
                    }
                }
                if (z16) {
                    m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE onStartHCEFinish has finished, return", null);
                    return;
                }
                synchronized (d.class) {
                    z17 = d.f77529b;
                }
                if (z17) {
                    m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE onStartHCEOvertime has stop, return", null);
                    return;
                }
                HashMap map3 = new HashMap();
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - rVar.f77556r);
                Future future = rVar.f77557s;
                if (future != null) {
                    future.cancel(false);
                    rVar.f77557s = null;
                }
                if (string != null && !string.equals(rVar.f77552n.getAppId())) {
                    m2.e("MicroMsg.JsApiNFCStartHCE", "start HCESevice callback appId invalid, appId: %s", string);
                    map3.put("errCode", 13010);
                    b61.c.a(rVar.f77552n.getAppId(), 13010, iCurrentTimeMillis);
                    rVar.D(v.a(rVar, 13010, "fail: unknown error", map3));
                    return;
                }
                m2.j("MicroMsg.JsApiNFCStartHCE", "HCE start HCEService callback onRefreshed errCode: %d, errMsg: %s", Integer.valueOf(i18), string2);
                if (i18 == 0) {
                    String appId = rVar.f77552n.getAppId();
                    String str = d.f77528a;
                    v0 v0Var = d.f77530c;
                    if (str != null) {
                        m2.j("MicroMsg.HCEEventLogic", "remove HCELifeCycleListener before add, appId: %s", str);
                        x0.e(d.f77528a, v0Var);
                    }
                    d.f77528a = appId;
                    x0.a(appId, v0Var);
                    map3.put("errCode", Integer.valueOf(i18));
                    rVar.D(v.a(rVar, i18, "ok", map3));
                } else {
                    map3.put("errCode", Integer.valueOf(i18));
                    rVar.D(v.a(rVar, i18, "fail: " + string2, map3));
                }
                b61.c.a(rVar.f77552n.getAppId(), i18, iCurrentTimeMillis);
                synchronized (d.class) {
                    d.f77529b = true;
                }
            }
        };
        if (cls == null) {
            this.f77549h = HCEService.class;
        } else {
            this.f77549h = cls;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiNFCStartHCE", "appbrand start HCE, data: %s", jSONObject.toString());
        this.f77552n = lVar;
        this.f77553o = i16;
        this.f77554p = jSONObject;
        synchronized (this.f77558t) {
            this.f77559u = false;
        }
        this.f77555q = this.f77554p.optInt("time_limit", 1500);
        C(new n(this), false);
    }

    public final void D(String str) {
        m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE callback result: %s", str);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77552n;
        if (lVar != null) {
            lVar.a(this.f77553o, str);
        }
        if (this.f77550i == null || this.f77551m == null) {
            return;
        }
        m2.j("MicroMsg.JsApiNFCStartHCE", "startHCE callback unregister lifecycle callback", null);
        this.f77550i.getApplication().unregisterActivityLifecycleCallbacks(this.f77551m);
    }
}
