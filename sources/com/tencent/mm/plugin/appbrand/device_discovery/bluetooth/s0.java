package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class s0 extends BluetoothGattCallback {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f73529a = new ConcurrentHashMap();

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i16, int i17) {
        BluetoothDevice device;
        Boolean bool = null;
        String address = (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) ? null : device.getAddress();
        p21.a.f323746a.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "onConnectionStateChange, gatt(" + address + "), status: " + i16 + ", newState: " + i17);
        if (address == null) {
            return;
        }
        if (2 == i17) {
            bool = Boolean.TRUE;
        } else if (i17 == 0) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            bool.booleanValue();
            boolean z16 = i16 == 0;
            boolean zBooleanValue = bool.booleanValue();
            ConcurrentHashMap concurrentHashMap = this.f73529a;
            if (zBooleanValue && z16) {
                d1 d1Var = (d1) concurrentHashMap.get(address);
                if (d1Var != null) {
                    d1Var.a(address, bool.booleanValue());
                    return;
                }
                return;
            }
            if (!bool.booleanValue() && !z16) {
                d1 d1Var2 = (d1) concurrentHashMap.get(address);
                if (d1Var2 != null) {
                    d1Var2.a(address, bool.booleanValue());
                }
                u0.f73535a.getClass();
                if (u0.f73536b) {
                    concurrentHashMap.remove(address);
                    BluetoothGatt bluetoothGatt2 = (BluetoothGatt) u0.f73539e.remove(address);
                    if (bluetoothGatt2 != null) {
                        s65.a1.f(new q0(bluetoothGatt2));
                        return;
                    }
                    return;
                }
                return;
            }
            if ((!bool.booleanValue() || z16) && (bool.booleanValue() || !z16)) {
                return;
            }
            u0.f73535a.getClass();
            if (u0.f73536b) {
                concurrentHashMap.remove(address);
                BluetoothGatt bluetoothGatt3 = (BluetoothGatt) u0.f73539e.remove(address);
                if (bluetoothGatt3 != null) {
                    s65.a1.f(new q0(bluetoothGatt3));
                }
            }
        }
    }
}
