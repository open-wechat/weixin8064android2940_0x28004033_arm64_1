package f41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public final class a0 {

    /* renamed from: b */
    public BluetoothGattServer f225792b;

    /* renamed from: c */
    public com.tencent.mm.plugin.appbrand.jsapi.l f225793c;

    /* renamed from: g */
    public b f225797g;

    /* renamed from: a */
    public e0 f225791a = e0.f225813d;

    /* renamed from: d */
    public int f225794d = -1;

    /* renamed from: e */
    public final CopyOnWriteArrayList f225795e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final Map f225796f = new HashMap();

    public final BluetoothGattServer a() {
        BluetoothGattServer bluetoothGattServer = this.f225792b;
        if (bluetoothGattServer != null) {
            return bluetoothGattServer;
        }
        kotlin.jvm.internal.o.o("gattServer");
        throw null;
    }

    public final void b(UUID serviceId, UUID characteristicId, boolean z16, int i16, String base64Value) {
        kotlin.jvm.internal.o.g(serviceId, "serviceId");
        kotlin.jvm.internal.o.g(characteristicId, "characteristicId");
        kotlin.jvm.internal.o.g(base64Value, "base64Value");
        if (m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            try {
                BluetoothGattService service = a().getService(serviceId);
                if (service == null) {
                    m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: server == null", null);
                    return;
                }
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(characteristicId);
                if (characteristic == null) {
                    m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: characteristic == null", null);
                    return;
                }
                characteristic.setValue(m41.b.a(Base64.decode(base64Value, 2)));
                if (z16) {
                    b bVar = this.f225797g;
                    kotlin.jvm.internal.o.d(bVar);
                    Iterator it = bVar.f225798a.iterator();
                    while (it.hasNext()) {
                        m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: notifyCharacteristicChanged res = %s", String.valueOf(a().notifyCharacteristicChanged((BluetoothDevice) it.next(), characteristic, false)));
                    }
                } else {
                    b bVar2 = this.f225797g;
                    kotlin.jvm.internal.o.d(bVar2);
                    Iterator it5 = bVar2.f225798a.iterator();
                    while (it5.hasNext()) {
                        m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: notifyCharacteristicChanged res = %s", String.valueOf(a().notifyCharacteristicChanged((BluetoothDevice) it5.next(), characteristic, true)));
                    }
                }
                b bVar3 = this.f225797g;
                kotlin.jvm.internal.o.d(bVar3);
                x xVar = (x) ((ConcurrentHashMap) bVar3.f225799b).get(Integer.valueOf(i16));
                if (xVar == null) {
                    m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: #" + i16 + " callbackId -> pendingResp is null", null);
                    return;
                }
                m2.j("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: device = %s, requestId = %s", xVar.f225850a.toString(), String.valueOf(xVar.f225851b));
                if (!a().sendResponse(xVar.f225850a, xVar.f225851b, 0, xVar.f225852c, characteristic.getValue())) {
                    m2.e("MicroMsg.BLE.PeripheralBleServer", "sendPendingRespFail", null);
                }
                b bVar4 = this.f225797g;
                kotlin.jvm.internal.o.d(bVar4);
                ((ConcurrentHashMap) bVar4.f225799b).remove(Integer.valueOf(i16));
            } catch (SecurityException e16) {
                m2.e("MicroMsg.BLE.PeripheralBleServer", "handleCharacteristicWriteAction: " + e16.getMessage(), null);
            }
        }
    }

    public final void c() {
        Map map;
        ((HashMap) this.f225796f).clear();
        try {
            if (this.f225792b != null) {
                a().close();
            }
        } catch (SecurityException unused) {
        }
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        if (bluetoothAdapterD != null) {
            d(bluetoothAdapterD);
        }
        b bVar = this.f225797g;
        if (bVar != null && (map = bVar.f225799b) != null) {
            ((ConcurrentHashMap) map).clear();
        }
        this.f225797g = null;
        this.f225791a = e0.f225816g;
    }

    public final void d(BluetoothAdapter adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        BluetoothLeAdvertiser bluetoothLeAdvertiser = adapter.getBluetoothLeAdvertiser();
        if (bluetoothLeAdvertiser == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<AdvertiseCallback> copyOnWriteArrayList = this.f225795e;
        for (AdvertiseCallback advertiseCallback : copyOnWriteArrayList) {
            try {
                bluetoothLeAdvertiser.stopAdvertising(advertiseCallback);
            } catch (SecurityException e16) {
                m2.e("MicroMsg.BLE.PeripheralBleServer", "stopAdvertising: " + e16.getMessage(), null);
            }
            arrayList.add(advertiseCallback);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.remove((AdvertiseCallback) it.next());
        }
    }
}
