package f41;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends BluetoothGattServerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f225798a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Map f225799b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public a0 f225800c;

    public final boolean a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            m2.j("MicroMsg.BLE.GattServerCallbackImpl", "deviceNotExist: device == null", null);
            return true;
        }
        HashSet hashSet = this.f225798a;
        ArrayList arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((BluetoothDevice) it.next()).getAddress());
        }
        if (arrayList.contains(bluetoothDevice.getAddress())) {
            return false;
        }
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "deviceNotExist: is not contain device", null);
        return true;
    }

    public final a0 b() {
        a0 a0Var = this.f225800c;
        if (a0Var != null) {
            return a0Var;
        }
        kotlin.jvm.internal.o.o("server");
        throw null;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicReadRequest(BluetoothDevice device, int i16, int i17, BluetoothGattCharacteristic characteristic) throws JSONException {
        ConcurrentHashMap concurrentHashMap;
        boolean z16;
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(characteristic, "characteristic");
        super.onCharacteristicReadRequest(device, i16, i17, characteristic);
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "Device tried to read characteristic: " + characteristic.getUuid(), null);
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "Value: " + Arrays.toString(characteristic.getValue()), null);
        if (!m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            m2.e("MicroMsg.BLE.GattServerCallbackImpl", "onCharacteristicReadRequest: no permission", null);
            return;
        }
        if (a(device)) {
            return;
        }
        if (i17 != 0) {
            try {
                b().a().sendResponse(device, i16, 7, i17, characteristic.getValue());
                return;
            } catch (SecurityException unused) {
                m2.e("MicroMsg.BLE.GattServerCallbackImpl", "onCharacteristicReadRequest: no permission", null);
                return;
            }
        }
        int iC = m41.a.c();
        while (true) {
            concurrentHashMap = (ConcurrentHashMap) this.f225799b;
            if (!concurrentHashMap.containsKey(Integer.valueOf(iC))) {
                break;
            } else {
                iC = m41.a.c();
            }
        }
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "onCharacteristicReadRequest: callbackId = %d", Integer.valueOf(iC));
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = b().f225793c;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
        String address = device.getAddress();
        kotlin.jvm.internal.o.f(address, "getAddress(...)");
        int i18 = b().f225794d;
        String string = characteristic.getService().getUuid().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String string2 = characteristic.getUuid().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        m2.j("MicroMsg.BLE.BlePeripheralPublishEventFuns", "jOnCharacteristicReadRequest: serverID = " + i18 + ", serviceUUID = " + string + ",\" +\n        \" characteristicUUID = " + string2 + ", callbackId = " + iC, null);
        try {
            v vVar = new v();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("serverId", i18);
            jSONObject.put("serviceId", string);
            jSONObject.put("characteristicId", string2);
            jSONObject.put("callbackId", iC);
            jSONObject.put("deviceId", address);
            vVar.r(jSONObject.toString());
            vVar.p(lVar);
            vVar.m();
            z16 = true;
        } catch (JSONException e16) {
            m2.e("MicroMsg.BLE.BlePeripheralPublishEventFuns", "OnCharacteristicReadRequest: fail", e16);
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.BLE.GattServerCallbackImpl", "onCharacteristicReadRequest: pendingWriteReqList ret = " + ((x) concurrentHashMap.put(Integer.valueOf(iC), new x(device, i16, i17))) + " id = " + iC, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // android.bluetooth.BluetoothGattServerCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCharacteristicWriteRequest(android.bluetooth.BluetoothDevice r17, int r18, android.bluetooth.BluetoothGattCharacteristic r19, boolean r20, boolean r21, int r22, byte[] r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f41.b.onCharacteristicWriteRequest(android.bluetooth.BluetoothDevice, int, android.bluetooth.BluetoothGattCharacteristic, boolean, boolean, int, byte[]):void");
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onConnectionStateChange(BluetoothDevice device, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(device, "device");
        super.onConnectionStateChange(device, i16, i17);
        HashSet hashSet = this.f225798a;
        if (i16 != 0) {
            hashSet.remove(device);
            m2.e("MicroMsg.BLE.GattServerCallbackImpl", "Error when connecting: " + i16, null);
            return;
        }
        if (i17 == 0) {
            hashSet.remove(device);
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = b().f225793c;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("component");
                throw null;
            }
            String address = device.getAddress();
            kotlin.jvm.internal.o.f(address, "getAddress(...)");
            a.a(lVar, address, String.valueOf(b().f225794d), false);
            b().f225791a = e0.f225814e;
            return;
        }
        if (i17 != 2) {
            return;
        }
        hashSet.add(device);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = b().f225793c;
        if (lVar2 == null) {
            kotlin.jvm.internal.o.o("component");
            throw null;
        }
        String address2 = device.getAddress();
        kotlin.jvm.internal.o.f(address2, "getAddress(...)");
        a.a(lVar2, address2, String.valueOf(b().f225794d), true);
        b().f225791a = e0.f225815f;
        device.getAddress();
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorReadRequest(BluetoothDevice bluetoothDevice, int i16, int i17, BluetoothGattDescriptor descriptor) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        super.onDescriptorReadRequest(bluetoothDevice, i16, i17, descriptor);
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "Device tried to read descriptor: " + descriptor.getUuid(), null);
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "Value: " + Arrays.toString(descriptor.getValue()), null);
        if (!m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            m2.s("MicroMsg.BLE.GattServerCallbackImpl", "onDescriptorReadRequest: no permission", null);
            return;
        }
        try {
            if (i17 != 0) {
                b().a().sendResponse(bluetoothDevice, i16, 7, i17, null);
            } else {
                b().a().sendResponse(bluetoothDevice, i16, 0, i17, descriptor.getValue());
            }
        } catch (SecurityException e16) {
            m2.e("MicroMsg.BLE.GattServerCallbackImpl", "onDescriptorReadRequest: " + e16.getMessage(), null);
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorWriteRequest(BluetoothDevice bluetoothDevice, int i16, BluetoothGattDescriptor descriptor, boolean z16, boolean z17, int i17, byte[] value) {
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        kotlin.jvm.internal.o.g(value, "value");
        super.onDescriptorWriteRequest(bluetoothDevice, i16, descriptor, z16, z17, i17, value);
        if (!m41.a.d("android.permission.BLUETOOTH_CONNECT")) {
            m2.s("MicroMsg.BLE.GattServerCallbackImpl", "onDescriptorWriteRequest: android.permission.BLUETOOTH_CONNECT is not granted", null);
            return;
        }
        try {
            Objects.toString(descriptor.getUuid());
            Arrays.toString(value);
            if (z17) {
                b().a().sendResponse(bluetoothDevice, i16, 0, 0, null);
            }
        } catch (SecurityException e16) {
            m2.e("MicroMsg.BLE.GattServerCallbackImpl", "onDescriptorWriteRequest: " + e16.getMessage(), null);
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onNotificationSent(BluetoothDevice bluetoothDevice, int i16) {
        super.onNotificationSent(bluetoothDevice, i16);
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onServiceAdded(int i16, BluetoothGattService bluetoothGattService) {
        di5.l lVar;
        Timer timer;
        super.onServiceAdded(i16, bluetoothGattService);
        if (bluetoothGattService == null || bluetoothGattService.getUuid() == null) {
            return;
        }
        m2.j("MicroMsg.BLE.GattServerCallbackImpl", "onServiceAdded: " + bluetoothGattService.getUuid(), null);
        a0 a0VarB = b();
        UUID uuid = bluetoothGattService.getUuid();
        kotlin.jvm.internal.o.f(uuid, "getUuid(...)");
        HashMap map = (HashMap) a0VarB.f225796f;
        oh5.l lVar2 = (oh5.l) map.get(uuid);
        if (lVar2 != null && (timer = (Timer) lVar2.f319908e) != null) {
            timer.cancel();
        }
        oh5.l lVar3 = (oh5.l) map.get(uuid);
        if (lVar3 != null && (lVar = (di5.l) lVar3.f319907d) != null) {
            lVar.invoke(Boolean.TRUE);
        }
        map.remove(uuid);
    }
}
