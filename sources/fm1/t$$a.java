package fm1;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final /* synthetic */ class t$$a implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f231749a;

    public final void a(boolean z16) {
        t tVar = this.f231749a;
        tVar.getClass();
        m2.j("MicroMsg.CardLbsOrBluetooth", "onRequestPermissionResult, granted: %b", Boolean.valueOf(z16));
        if (z16) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "[BluetoothTrace] start scan", null);
            m2.n("MicroMsg.CardLbsOrBluetooth", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
            BluetoothAdapter bluetoothAdapter = tVar.f231741b;
            BluetoothAdapter.LeScanCallback leScanCallback = tVar.f231747h;
            ArrayList arrayList = new ArrayList();
            arrayList.add(leScanCallback);
            Collections.reverse(arrayList);
            m2.j("MicroMsg.CardLbsOrBluetooth", "startLeScan isOK:%b", Boolean.valueOf(((Boolean) ie0.a.k(bluetoothAdapter, arrayList.toArray(), "com/tencent/mm/plugin/card/mgr/CardLbsOrBluetoothInfoManager$BluetoothHelper", "lambda$startScanBluetooth$0", "(Z)V", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue()));
            tVar.f231740a = true;
        }
    }
}
