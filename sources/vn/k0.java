package vn;

import android.bluetooth.BluetoothAdapter;
import android.os.Build;

/* loaded from: classes8.dex */
public class k0 extends r0 {
    @Override // vn.r0
    public String b() {
        BluetoothAdapter defaultAdapter;
        try {
            if (Build.VERSION.SDK_INT >= 31 || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null || !defaultAdapter.isEnabled()) {
                return null;
            }
            return defaultAdapter.getAddress();
        } catch (Exception unused) {
            return null;
        }
    }
}
