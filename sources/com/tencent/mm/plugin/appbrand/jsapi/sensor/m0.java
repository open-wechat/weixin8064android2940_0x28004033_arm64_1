package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.i2;
import nt0.k2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 {

    /* renamed from: d */
    public static final HashMap f78124d = new HashMap();

    /* renamed from: a */
    public SensorManager f78125a;

    /* renamed from: b */
    public final Handler f78126b;

    /* renamed from: c */
    public String f78127c = null;

    public m0(String str) {
        HandlerThread handlerThreadA;
        String str2 = "MicroMsg.UnitSensor." + str;
        HashMap map = f78124d;
        synchronized (map) {
            handlerThreadA = (HandlerThread) map.get(str2);
            if (handlerThreadA == null) {
                int i16 = wd5.i.f391268b;
                handlerThreadA = wd5.f.a(str2, 5);
                map.put(str2, handlerThreadA);
            }
        }
        if (handlerThreadA.getLooper() == null) {
            handlerThreadA.start();
        }
        this.f78126b = new Handler(handlerThreadA.getLooper());
    }

    public com.tencent.mm.plugin.appbrand.jsapi.file.v a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, l0 l0Var, String str, List list) {
        String appId = lVar.getAppId();
        this.f78127c = str;
        boolean zOptBoolean = jSONObject.optBoolean("enable");
        int iOptInt = jSONObject.optInt("interval", 200);
        m2.j("MicroMsg.UnitSensor", "sessionId:%s,interval:%s,enable:%b", str, Integer.valueOf(iOptInt), Boolean.valueOf(zOptBoolean));
        if (this.f78125a == null) {
            this.f78125a = (SensorManager) a3.f181960a.getSystemService("sensor");
        }
        if (this.f78125a == null) {
            m2.j("MicroMsg.UnitSensor", "getSystemService(SENSOR_SERVICE) failed.", null);
            return new com.tencent.mm.plugin.appbrand.jsapi.file.v("fail:null system service", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Sensor defaultSensor = this.f78125a.getDefaultSensor(((Integer) it.next()).intValue());
            if (defaultSensor == null) {
                m2.j("MicroMsg.UnitSensor", "get sensor failed.", null);
                return new com.tencent.mm.plugin.appbrand.jsapi.file.v("fail:null sensor", new Object[0]);
            }
            arrayList.add(defaultSensor);
        }
        if (!zOptBoolean) {
            i2 i2VarE = k2.d().e(str);
            if (i2VarE == null) {
                m2.j("MicroMsg.UnitSensor", "unregister sensor event listener failed, keyValueSet do not exist.", null);
                return new com.tencent.mm.plugin.appbrand.jsapi.file.v("fail:fail to disable, not enable?", new Object[0]);
            }
            l0 l0Var2 = (l0) i2VarE.c("sensor_event_listener", null);
            if (l0Var2 == null) {
                m2.j("MicroMsg.UnitSensor", "unregister sensor event listener failed, listener do not exist.", null);
                return new com.tencent.mm.plugin.appbrand.jsapi.file.v("fail:fail to disable, not enable?", new Object[0]);
            }
            this.f78125a.unregisterListener(l0Var2);
            x0.e(appId, l0Var2);
            l0Var2.h(true);
            i2VarE.h();
            m2.j("MicroMsg.UnitSensor", "unregister sensor finished(%s).", str);
            return new com.tencent.mm.plugin.appbrand.jsapi.file.v("ok", new Object[0]);
        }
        i2 i2VarB = k2.d().b(str);
        if (i2VarB == null) {
            i2VarB = k2.d().c(str, true);
        }
        if (((l0) i2VarB.c("sensor_event_listener", null)) != null) {
            m2.s("MicroMsg.UnitSensor", "register failed, sensorEventListener has already registered.", null);
            return new com.tencent.mm.plugin.appbrand.jsapi.file.v("fail, has enable, should stop pre operation", new Object[0]);
        }
        x0.a(appId, l0Var);
        i2VarB.i("sensor_event_listener", l0Var);
        Iterator it5 = arrayList.iterator();
        boolean zRegisterListener = false;
        while (it5.hasNext()) {
            zRegisterListener = this.f78125a.registerListener(l0Var, (Sensor) it5.next(), iOptInt != 0 ? iOptInt != 20 ? iOptInt != 60 ? 3 : 2 : 1 : 0, this.f78126b);
            if (!zRegisterListener) {
                break;
            }
        }
        if (!zRegisterListener) {
            this.f78125a.unregisterListener(l0Var);
            l0Var.h(true);
            x0.e(appId, l0Var);
            i2VarB.h();
            k2.d().e(str);
        }
        m2.j("MicroMsg.UnitSensor", "register sensor finished(s : %s, r : %s).", str, Boolean.valueOf(zRegisterListener));
        return new com.tencent.mm.plugin.appbrand.jsapi.file.v(zRegisterListener ? "ok" : "fail:system error", new Object[0]);
    }

    public void b(l0 l0Var) {
        this.f78125a.unregisterListener(l0Var);
        if (TextUtils.isEmpty(this.f78127c)) {
            return;
        }
        k2.d().e(this.f78127c);
    }
}
