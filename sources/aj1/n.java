package aj1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n implements BluetoothAdapter.LeScanCallback {

    /* renamed from: i, reason: collision with root package name */
    public static n f3940i;

    /* renamed from: d, reason: collision with root package name */
    public final Context f3941d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f3942e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3943f;

    /* renamed from: g, reason: collision with root package name */
    public final BluetoothAdapter f3944g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f3945h;

    public n(Context context) {
        if (context == null) {
            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "no context for scaner", null);
            return;
        }
        this.f3941d = context;
        this.f3942e = new ArrayList();
        this.f3943f = false;
        this.f3944g = null;
        this.f3945h = null;
        this.f3944g = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        this.f3945h = new q3("BluetoothLEScanerThread");
    }

    public final boolean a(m mVar) {
        ArrayList arrayList;
        int i16 = 0;
        if (mVar == null) {
            m2.e("MicroMsg.exdevice.BluetoothLEScaner", "callback is null", null);
            return false;
        }
        while (true) {
            arrayList = this.f3942e;
            if (i16 >= arrayList.size()) {
                i16 = -1;
                break;
            }
            if (((m) arrayList.get(i16)) == mVar) {
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return arrayList.add(mVar);
        }
        m2.s("MicroMsg.exdevice.BluetoothLEScaner", "callback has in queue. pass", null);
        return true;
    }

    public boolean b(boolean z16, m mVar) {
        Boolean bool = (Boolean) new k(this, z16, mVar).a(this.f3945h);
        nh5.a.g(null, bool != null);
        return bool.booleanValue();
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        bluetoothDevice.getAddress();
        bluetoothDevice.getName();
        ew1.i.a(bArr);
        this.f3942e.size();
        this.f3945h.post(new l(this, bluetoothDevice, i16, bArr));
    }
}
