package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/device_discovery/bluetooth/BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1", "Landroid/content/BroadcastReceiver;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BluetoothAbility4DeviceDiscovery$sysBluetoothStateChangeListener$2$1 extends BroadcastReceiver {
    public final void a() {
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        Boolean bool = null;
        Integer numValueOf = bluetoothAdapterD != null ? Integer.valueOf(bluetoothAdapterD.getState()) : null;
        if (numValueOf == null) {
            p21.a.f323746a.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "get#isCurBluetoothOn, state is null");
        } else if (12 == numValueOf.intValue()) {
            bool = Boolean.TRUE;
        } else if (10 == numValueOf.intValue()) {
            bool = Boolean.FALSE;
        } else {
            p21.a.f323746a.b("MicroMsg.AppBrand.BluetoothAbility4DeviceDiscovery", "get#isCurBluetoothOn, state: " + numValueOf);
        }
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            c1 c1Var = u0.f73537c;
            if (c1Var != null) {
                c1Var.onBluetoothStateChange(zBooleanValue);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a();
    }
}
