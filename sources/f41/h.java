package f41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothManager;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f225823d;

    /* renamed from: e */
    public final /* synthetic */ int f225824e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225825f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(0);
        this.f225823d = iVar;
        this.f225824e = i16;
        this.f225825f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iC;
        BluetoothGattServer bluetoothGattServerOpenGattServer;
        HashMap map = new HashMap();
        d0 d0Var = d0.f225808a;
        boolean z16 = false;
        if (((ConcurrentHashMap) d0.f225809b).size() + 1 > 10) {
            m2.j("MicroMsg.BLE.JsApiCreateBLEPeripheralServer", "invoke: out of bound", null);
            m41.a.a(this.f225823d, this.f225824e, this.f225825f, 10008, "fail: servers count overflow", null, 16, null);
        } else {
            com.tencent.mm.plugin.appbrand.jsapi.l component = this.f225825f;
            kotlin.jvm.internal.o.g(component, "component");
            synchronized (d0Var) {
                if (d0.f225810c == null) {
                    d0.f225810c = new b0();
                    x0.a(component.getAppId(), d0.f225810c);
                }
                if (d0.f225811d == null) {
                    d0.f225811d = new c0(component);
                    com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g.f75565a.a(component.getAppId(), d0.f225811d);
                }
                if (d0.f225812e) {
                    iC = -1;
                } else {
                    do {
                        iC = m41.a.c();
                    } while (((ConcurrentHashMap) d0.f225809b).containsKey(Integer.valueOf(iC)));
                    a0 a0Var = new a0();
                    BluetoothManager bluetoothManagerE = m41.b.e();
                    boolean zC = m41.b.c() & true;
                    BluetoothAdapter bluetoothAdapterD = m41.b.d();
                    if (bluetoothAdapterD != null) {
                        bluetoothAdapterD.isMultipleAdvertisementSupported();
                        bluetoothAdapterD.isOffloadedFilteringSupported();
                        bluetoothAdapterD.isOffloadedScanBatchingSupported();
                        bluetoothAdapterD.getBluetoothLeAdvertiser();
                        z16 = bluetoothAdapterD.getBluetoothLeAdvertiser() != null;
                    }
                    if ((!(zC & z16) || !m41.b.b()) || bluetoothManagerE == null) {
                        e0 e0Var = e0.f225813d;
                    } else {
                        a0Var.f225791a = e0.f225814e;
                        a0Var.f225793c = component;
                        a0Var.f225794d = iC;
                        b bVar = new b();
                        a0Var.f225797g = bVar;
                        try {
                            bluetoothGattServerOpenGattServer = bluetoothManagerE.openGattServer(a3.f181960a, bVar);
                        } catch (SecurityException e16) {
                            m2.e("MicroMsg.BLE.PeripheralBleServer", "openGattServer: " + e16.getMessage(), null);
                            bluetoothGattServerOpenGattServer = null;
                        }
                        if (bluetoothGattServerOpenGattServer == null) {
                            a0Var.f225791a = e0.f225817h;
                        } else {
                            a0Var.f225792b = bluetoothGattServerOpenGattServer;
                            b bVar2 = a0Var.f225797g;
                            kotlin.jvm.internal.o.d(bVar2);
                            bVar2.f225800c = a0Var;
                        }
                    }
                    ((ConcurrentHashMap) d0.f225809b).put(Integer.valueOf(iC), a0Var);
                }
            }
            a0 a0VarB = d0.f225808a.b(iC);
            if (a0VarB == null || a0VarB.f225791a != e0.f225814e) {
                m41.a.a(this.f225823d, this.f225824e, this.f225825f, 10001, "fail:not available", null, 16, null);
            } else {
                m2.j("MicroMsg.BLE.JsApiCreateBLEPeripheralServer", "invoke: serverId = " + iC, null);
                map.put("serverId", Integer.valueOf(iC));
                m41.a.b(this.f225823d, this.f225824e, this.f225825f, map);
            }
        }
        return f0.f319900a;
    }
}
