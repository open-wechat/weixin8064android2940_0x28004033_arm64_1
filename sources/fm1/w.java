package fm1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import wq4.ql;

/* loaded from: classes10.dex */
public class w implements BluetoothAdapter.LeScanCallback {

    /* renamed from: d */
    public final /* synthetic */ t f231755d;

    public w(t tVar) {
        this.f231755d = tVar;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        byte[] bArr2 = null;
        if (bluetoothDevice == null) {
            m2.e("MicroMsg.CardLbsOrBluetooth", "device is null, return", null);
            return;
        }
        t tVar = this.f231755d;
        ql qlVar = tVar.f231748i.f231726r;
        if (qlVar == null || x8.K0(qlVar.f408377d)) {
            return;
        }
        String name = bluetoothDevice.getName();
        if (name == null) {
            name = "";
        }
        String address = bluetoothDevice.getAddress();
        if (name.equals(tVar.f231748i.f231726r.f408377d)) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "onLeScan for deviceId:%s, name:%s, rssi:%d", address, name, Integer.valueOf(i16));
            tVar.getClass();
            if (bArr != null) {
                int i17 = 0;
                while (i17 < bArr.length) {
                    int i18 = i17 + 1;
                    int i19 = bArr[i17] & 255;
                    if (i19 == 0) {
                        break;
                    }
                    int i26 = i19 - 1;
                    int i27 = i18 + 1;
                    if ((bArr[i18] & 255) == 255) {
                        byte b16 = bArr[i27 + 1];
                        byte b17 = bArr[i27];
                        bArr2 = new byte[i26];
                        System.arraycopy(bArr, i27, bArr2, 0, i26);
                    }
                    i17 = i26 + i27;
                }
            }
            ((ConcurrentHashMap) tVar.f231743d).put(address, new x(address, i16, name, bArr2));
        }
    }
}
