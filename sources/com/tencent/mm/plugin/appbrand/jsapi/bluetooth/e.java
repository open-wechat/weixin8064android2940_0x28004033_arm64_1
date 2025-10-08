package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.plugin.appbrand.v0 implements o {

    /* renamed from: d, reason: collision with root package name */
    public final String f75552d;

    /* renamed from: f, reason: collision with root package name */
    public g41.c f75554f;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f75553e = false;

    /* renamed from: g, reason: collision with root package name */
    public final List f75555g = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final List f75556h = new CopyOnWriteArrayList();

    public e(String str) {
        this.f75552d = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o
    public void a(f fVar) {
        m2.j("MicroMsg.ble.BleWorker", "onAuthorizeStateChange, newState: " + fVar, new Object[0]);
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            b.a(this.f75552d);
        } else if (iOrdinal == 1) {
            this.f75553e = false;
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f75553e = true;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        b.a(this.f75552d);
    }

    public void h(String str, k41.c cVar, k41.d dVar) {
        h41.k kVar;
        g41.c cVarI = i();
        if (cVarI != null) {
            h41.i iVar = cVarI.f236002a;
            synchronized (iVar) {
                Map map = iVar.f258898b;
                if (map == null) {
                    m2.s("MicroMsg.Ble.BleConnectMgr", "getWorker, connectWorkers is null", new Object[0]);
                    kVar = null;
                } else {
                    h41.k kVar2 = (h41.k) ((ConcurrentHashMap) map).get(str);
                    if (kVar2 == null) {
                        kVar2 = new h41.k(iVar.f258897a, str, iVar);
                        kVar2.n();
                        kVar2.f258911i = new h41.e(iVar);
                        kVar2.f258910h = new h41.f(iVar);
                        kVar2.f258912j = iVar.f258901e;
                        ((ConcurrentHashMap) iVar.f258898b).put(str, kVar2);
                    }
                    kVar = kVar2;
                }
            }
            if (kVar != null) {
                m2.j(kVar.f258903a, "deviceId:%s aciton:%s", kVar.f258905c, cVar);
                h41.d dVar2 = kVar.f258906d;
                if (dVar2 == null) {
                    return;
                }
                cVar.f286112a = kVar;
                cVar.f286113b = dVar2;
                cVar.f286114c = dVar;
                m2.j("MicroMsg.Ble.BleConnectDispatcher", "doAction %s", cVar);
                if (!cVar.f286119h) {
                    if (cVar.f286118g) {
                        dVar2.f258893d.postDelayed(new h41.b(dVar2, cVar), cVar.f286121j);
                        return;
                    } else {
                        cVar.k();
                        return;
                    }
                }
                Queue queue = dVar2.f258890a;
                if (queue == null) {
                    return;
                }
                ((ConcurrentLinkedQueue) queue).add(cVar);
                dVar2.k();
            }
        }
    }

    public final synchronized g41.c i() {
        g41.c cVar;
        cVar = this.f75554f;
        if (cVar == null) {
            m2.s("MicroMsg.ble.BleWorker", "getBleManager, bleManager is null", new Object[0]);
        }
        return cVar;
    }

    public List j(String str, boolean z16) {
        g41.c cVarI = i();
        if (cVarI == null) {
            return null;
        }
        Map map = cVarI.f236002a.f258898b;
        if (map == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "getServices, connectWorkers is null", new Object[0]);
            return null;
        }
        h41.k kVar = (h41.k) map.get(str);
        if (kVar == null) {
            m2.s("MicroMsg.Ble.BleConnectMgr", "getServices, connectWorker is null", new Object[0]);
            return null;
        }
        if (z16) {
            return kVar.m();
        }
        synchronized (kVar) {
            BluetoothGatt bluetoothGatt = kVar.f258907e;
            if (bluetoothGatt == null) {
                m2.e(kVar.f258903a, "[getServicesNoCache] bluetoothGatt is null, err", new Object[0]);
                return null;
            }
            if (x8.K0(kVar.f258905c)) {
                m2.e(kVar.f258903a, "[getServicesNoCache] deviceId is null, err", new Object[0]);
                return null;
            }
            List<BluetoothGattService> services = bluetoothGatt.getServices();
            if (services == null) {
                m2.s(kVar.f258903a, "[getServicesNoCache] bluetoothGattServices is null, err", new Object[0]);
                return null;
            }
            kVar.f258908f = new ArrayList();
            ArrayList arrayList = new ArrayList();
            for (BluetoothGattService bluetoothGattService : services) {
                k41.g gVar = new k41.g();
                gVar.f286141a = bluetoothGattService.getUuid().toString().toUpperCase();
                gVar.f286142b = bluetoothGattService.getType() == 0;
                if (gVar.f286141a.equals("00001800-0000-1000-8000-00805F9B34FB") || gVar.f286141a.equals("00001801-0000-1000-8000-00805F9B34FB")) {
                    arrayList.add(gVar);
                } else {
                    kVar.f258908f.add(gVar);
                }
            }
            if (arrayList.size() > 0) {
                kVar.f258908f.addAll(arrayList);
            }
            return new ArrayList(kVar.f258908f);
        }
    }
}
