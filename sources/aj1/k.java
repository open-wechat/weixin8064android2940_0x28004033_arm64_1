package aj1;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class k extends f8 {

    /* renamed from: h */
    public final /* synthetic */ boolean f3924h;

    /* renamed from: i */
    public final /* synthetic */ m f3925i;

    /* renamed from: j */
    public final /* synthetic */ n f3926j;

    public k(n nVar, boolean z16, m mVar) {
        this.f3926j = nVar;
        this.f3924h = z16;
        this.f3925i = mVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        boolean zHasSystemFeature;
        n nVar = this.f3926j;
        Context context = nVar.f3941d;
        boolean z16 = false;
        if (context == null) {
            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "not found context", null);
            zHasSystemFeature = false;
        } else {
            zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        }
        if (zHasSystemFeature) {
            BluetoothAdapter bluetoothAdapter = nVar.f3944g;
            if (bluetoothAdapter == null) {
                m2.e("MicroMsg.exdevice.BluetoothLEScaner", "not found BluetoothAdapter", null);
            } else {
                ArrayList arrayList = nVar.f3942e;
                boolean z17 = this.f3924h;
                m mVar = this.f3925i;
                if (z17) {
                    if (nVar.f3943f) {
                        m2.s("MicroMsg.exdevice.BluetoothLEScaner", "ble has scan. just add callback and return", null);
                        nVar.a(mVar);
                    } else {
                        m2.j("MicroMsg.exdevice.BluetoothLEScaner", "[BluetoothTrace] start scan", null);
                        m2.n("MicroMsg.exdevice.BluetoothLEScaner", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                        BluetoothAdapter bluetoothAdapter2 = nVar.f3944g;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(nVar);
                        Collections.reverse(arrayList2);
                        boolean zBooleanValue = ((Boolean) ie0.a.k(bluetoothAdapter2, arrayList2.toArray(), "com/tencent/mm/plugin/bluetooth/sdk/ble/BluetoothLEScaner", "scanImpl", "(ZLcom/tencent/mm/plugin/bluetooth/sdk/ble/BluetoothLEScaner$BLEScanCallback;)Z", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue();
                        if (zBooleanValue) {
                            nVar.f3943f = true;
                            nVar.a(mVar);
                        } else if (arrayList.size() <= 0) {
                            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "start BLE scan failed and callbacklist size is 0,start retry,and bluetooth state is(12 is on ,10 is off): " + bluetoothAdapter.getState(), null);
                            for (int i16 = 0; !zBooleanValue && i16 < 3; i16++) {
                                bluetoothAdapter.stopLeScan(nVar);
                                nVar.f3943f = false;
                                m2.e("MicroMsg.exdevice.BluetoothLEScaner", "start BLE scan failed,retry no " + i16 + " time", null);
                                m2.j("MicroMsg.exdevice.BluetoothLEScaner", "[BluetoothTrace] start scan", null);
                                m2.n("MicroMsg.exdevice.BluetoothLEScaner", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                                BluetoothAdapter bluetoothAdapter3 = nVar.f3944g;
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(nVar);
                                Collections.reverse(arrayList3);
                                zBooleanValue = ((Boolean) ie0.a.k(bluetoothAdapter3, arrayList3.toArray(), "com/tencent/mm/plugin/bluetooth/sdk/ble/BluetoothLEScaner", "scanImpl", "(ZLcom/tencent/mm/plugin/bluetooth/sdk/ble/BluetoothLEScaner$BLEScanCallback;)Z", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue();
                                if (zBooleanValue) {
                                    nVar.f3943f = true;
                                    nVar.a(mVar);
                                }
                            }
                        } else if (bluetoothAdapter.getState() == 12) {
                            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "start BLE scan failed when bluetooth state is on.", null);
                            nVar.f3943f = true;
                            nVar.a(mVar);
                        } else {
                            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "start BLE scan failed", null);
                        }
                        z16 = zBooleanValue;
                    }
                } else if (nVar.f3943f) {
                    if (mVar == null) {
                        m2.e("MicroMsg.exdevice.BluetoothLEScaner", "callback is null", null);
                    } else {
                        arrayList.remove(mVar);
                    }
                    if (mVar != null) {
                        mVar.a();
                    }
                    if (arrayList.size() <= 0) {
                        bluetoothAdapter.stopLeScan(nVar);
                        nVar.f3943f = false;
                    }
                } else {
                    m2.s("MicroMsg.exdevice.BluetoothLEScaner", "scan haven't started. just return, callback size = %d", Integer.valueOf(arrayList.size()));
                }
                z16 = true;
            }
        } else {
            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "this phone is not support BLE", null);
        }
        return Boolean.valueOf(z16);
    }
}
