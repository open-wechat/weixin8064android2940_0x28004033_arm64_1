package aj1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class m0 extends ScanCallback {

    /* renamed from: g */
    public static m0 f3933g;

    /* renamed from: a */
    public final Context f3934a;

    /* renamed from: b */
    public final ArrayList f3935b;

    /* renamed from: c */
    public boolean f3936c;

    /* renamed from: d */
    public final BluetoothManager f3937d;

    /* renamed from: e */
    public BluetoothLeScanner f3938e;

    /* renamed from: f */
    public final q3 f3939f;

    public m0(Context context) {
        if (context == null) {
            m2.e("MicroMsg.exdevice.NewBluetoothLEScanner", "No context for scanner", null);
            return;
        }
        this.f3934a = context;
        this.f3935b = new ArrayList();
        this.f3936c = false;
        this.f3938e = null;
        this.f3939f = null;
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        this.f3937d = bluetoothManager;
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        if (adapter != null) {
            this.f3938e = adapter.getBluetoothLeScanner();
        }
        this.f3939f = new q3("NewBluetoothLEScannerThread");
    }

    public final boolean a(l0 l0Var) {
        ArrayList arrayList;
        int i16 = 0;
        if (l0Var == null) {
            m2.e("MicroMsg.exdevice.NewBluetoothLEScanner", "callback is null", null);
            return false;
        }
        while (true) {
            arrayList = this.f3935b;
            if (i16 >= arrayList.size()) {
                i16 = -1;
                break;
            }
            if (((l0) arrayList.get(i16)) == l0Var) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return arrayList.add(l0Var);
        }
        m2.s("MicroMsg.exdevice.NewBluetoothLEScanner", "callback has in queue. pass", null);
        return true;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onBatchScanResults(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ScanResult scanResult = (ScanResult) it.next();
                scanResult.getDevice().getAddress();
                scanResult.getDevice().getName();
                ew1.i.a(scanResult.getScanRecord().getBytes());
            }
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int i16) {
        this.f3939f.post(new k0(this, i16));
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i16, ScanResult scanResult) {
        if (scanResult == null || scanResult.getScanRecord() == null) {
            return;
        }
        scanResult.getDevice().getAddress();
        scanResult.getDevice().getName();
        ew1.i.a(scanResult.getScanRecord().getBytes());
        this.f3935b.size();
        this.f3939f.post(new j0(this, scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes()));
    }
}
