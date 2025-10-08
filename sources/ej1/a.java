package ej1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import g70.f;
import h70.j;
import pp4.u;

/* loaded from: classes10.dex */
public abstract class a {
    public static boolean a() {
        if (h.a(31)) {
            return true;
        }
        ((f) ((j) n0.c(j.class))).getClass();
        return u.h(a3.f181960a, "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN");
    }

    public static boolean b() {
        if (h.a(31)) {
            return true;
        }
        ((f) ((j) n0.c(j.class))).getClass();
        return u.h(a3.f181960a, "android.permission.BLUETOOTH_CONNECT");
    }

    public static String c(BluetoothDevice bluetoothDevice) {
        return b() ? bluetoothDevice.getName() : "";
    }

    public static boolean d(Context context) {
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        m2.j("MicroMsg.exdevice.BluetoothSDKUtil", "isBLESupported, ret = %b", Boolean.valueOf(zHasSystemFeature));
        return zHasSystemFeature;
    }

    public static boolean e() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return false;
        }
        boolean zIsEnabled = defaultAdapter.isEnabled();
        m2.j("MicroMsg.exdevice.BluetoothSDKUtil", "isBluetoothOpen: %b", Boolean.valueOf(zIsEnabled));
        return zIsEnabled;
    }
}
