package m41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import java.util.UUID;

/* loaded from: classes8.dex */
public abstract class b {
    public static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return bArr;
        }
        m2.e("MicroMsg.Ble.BleHelper", "data is null", new Object[0]);
        return new byte[0];
    }

    public static boolean b() {
        if (d() == null) {
            return false;
        }
        return d().isEnabled();
    }

    public static boolean c() {
        return !h.a(18) && a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static synchronized BluetoothAdapter d() {
        BluetoothManager bluetoothManagerE = e();
        if (bluetoothManagerE != null) {
            return bluetoothManagerE.getAdapter();
        }
        m2.e("MicroMsg.Ble.BleHelper", "BluetoothManager is null err", new Object[0]);
        return null;
    }

    public static synchronized BluetoothManager e() {
        return (BluetoothManager) a3.f181960a.getSystemService("bluetooth");
    }

    public static boolean f(String str) {
        try {
            UUID.fromString(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
