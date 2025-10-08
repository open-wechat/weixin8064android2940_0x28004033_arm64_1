package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a */
    public static final Map f75542a = new HashMap();

    /* renamed from: b */
    public static BroadcastReceiver f75543b;

    /* renamed from: c */
    public static boolean f75544c;

    public static synchronized k41.m a(String str) {
        m2.j("MicroMsg.Ble.BleManager", "close appId:%s", str);
        Map map = f75542a;
        if (!((HashMap) map).containsKey(str)) {
            return k41.m.f286144e;
        }
        e eVar = (e) ((HashMap) map).remove(str);
        x0.e(str, eVar);
        g.f75565a.b(str, eVar);
        if (eVar == null) {
            m2.j("MicroMsg.Ble.BleManager", "close, bleWorker is null", null);
        } else {
            synchronized (eVar) {
                g41.c cVar = eVar.f75554f;
                if (cVar != null) {
                    cVar.b();
                    eVar.f75554f = null;
                }
                ((CopyOnWriteArrayList) eVar.f75556h).clear();
                ((CopyOnWriteArrayList) eVar.f75555g).clear();
                eVar.f75553e = false;
            }
        }
        if (((HashMap) map).size() == 0) {
            synchronized (b.class) {
                if (f75543b != null) {
                    m2.j("MicroMsg.Ble.BleManager", "bluetoothStateListener uninit", null);
                    a3.f181960a.unregisterReceiver(f75543b);
                    f75543b = null;
                }
            }
        }
        return k41.m.f286144e;
    }

    public static synchronized e b(String str) {
        return (e) ((HashMap) f75542a).get(str);
    }

    public static synchronized void c() {
        if (f75543b == null) {
            m2.j("MicroMsg.Ble.BleManager", "bluetoothStateListener init", null);
            f75543b = new a();
            a3.f181960a.registerReceiver(f75543b, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            f75544c = m41.b.b();
        }
    }
}
