package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class u0 {

    /* renamed from: a */
    public static final u0 f73535a;

    /* renamed from: b */
    public static final boolean f73536b;

    /* renamed from: c */
    public static volatile c1 f73537c;

    /* renamed from: d */
    public static final oh5.g f73538d;

    /* renamed from: e */
    public static final ConcurrentHashMap f73539e;

    /* renamed from: f */
    public static final oh5.g f73540f;

    /* renamed from: g */
    public static final boolean f73541g;

    static {
        ki5.v[] vVarArr = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(u0.class, "trustAutoConnectWillBeCanceledAfterCallbackDisConnected", "getTrustAutoConnectWillBeCanceledAfterCallbackDisConnected()Z", 0))};
        u0 u0Var = new u0();
        f73535a = u0Var;
        boolean zBooleanValue = ((Boolean) new ue.s(Boolean.FALSE).b(u0Var, vVarArr[0])).booleanValue();
        m2.j("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "autoConnectWillBeCanceledAfterCallbackDisConnected: " + zBooleanValue, null);
        f73536b = zBooleanValue;
        f73538d = oh5.h.a(r0.f73527d);
        f73539e = new ConcurrentHashMap();
        f73540f = oh5.h.a(t0.f73531d);
        f73541g = m41.b.c();
    }

    public final boolean a(String deviceId, d1 gattConnectListener) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(gattConnectListener, "gattConnectListener");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "autoConnectGatt, deviceId: ".concat(deviceId));
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        BluetoothDevice remoteDevice = bluetoothAdapterD != null ? bluetoothAdapterD.getRemoteDevice(deviceId) : null;
        if (remoteDevice == null) {
            aVar.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "autoConnectGatt, bluetoothDevice is null");
            return false;
        }
        try {
            Context context = a3.f181960a;
            s0 s0Var = (s0) ((oh5.n) f73540f).getValue();
            s0Var.getClass();
            aVar.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "bindOnce, deviceId: ".concat(deviceId));
            s0Var.f73529a.put(deviceId, gattConnectListener);
            BluetoothGatt bluetoothGattConnectGatt = remoteDevice.connectGatt(context, true, s0Var, 2);
            if (bluetoothGattConnectGatt == null) {
                return false;
            }
            f73539e.put(deviceId, bluetoothGattConnectGatt);
            return true;
        } catch (Exception e16) {
            p21.a.f323746a.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "autoConnectGatt, connectGattCompat fail since " + e16);
            return false;
        }
    }

    public final boolean b(String deviceId) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "disAutoConnect, deviceId: ".concat(deviceId));
        BluetoothGatt bluetoothGatt = (BluetoothGatt) f73539e.remove(deviceId);
        if (bluetoothGatt == null) {
            return false;
        }
        s0 s0Var = (s0) ((oh5.n) f73540f).getValue();
        s0Var.getClass();
        aVar.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "unBind, deviceId: " + deviceId + ", originBond: " + (s0Var.f73529a.remove(deviceId) != null));
        try {
            s65.a1.f(new q0(bluetoothGatt));
        } catch (Exception e16) {
            p21.a.f323746a.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "disAutoConnect, disAutoConnect fail since " + e16);
        }
        return true;
    }

    public final void c(c1 c1Var) {
        f73537c = c1Var;
        if (c1Var != null) {
            BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1 bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1 = (BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1) ((oh5.n) f73538d).getValue();
            bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1.getClass();
            p21.a.f323746a.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "enable#sysBluetoothStateChangeListener");
            bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1.a();
            Context context = a3.f181960a;
            if (context != null) {
                context.registerReceiver(bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
                return;
            }
            return;
        }
        BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1 bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$12 = (BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1) ((oh5.n) f73538d).getValue();
        bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$12.getClass();
        p21.a.f323746a.a("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "disable#sysBluetoothStateChangeListener");
        try {
            Context context2 = a3.f181960a;
            if (context2 != null) {
                context2.unregisterReceiver(bluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$12);
            }
        } catch (Exception e16) {
            p21.a.f323746a.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "disable#sysBluetoothStateChangeListener, unregister fail since " + e16);
        }
    }
}
