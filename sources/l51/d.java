package l51;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class d {

    /* renamed from: a */
    public BluetoothAdapter f295835a;

    /* renamed from: d */
    public c f295838d;

    /* renamed from: b */
    public final Map f295836b = new ConcurrentHashMap();

    /* renamed from: c */
    public UUID[] f295837c = null;

    /* renamed from: e */
    public volatile boolean f295839e = false;

    /* renamed from: f */
    public long f295840f = 0;

    /* renamed from: g */
    public final Map f295841g = new ConcurrentHashMap();

    /* renamed from: h */
    public final BluetoothAdapter.LeScanCallback f295842h = new b(this);

    public d() {
        BluetoothManager bluetoothManager = (BluetoothManager) a3.f181960a.getSystemService("bluetooth");
        if (bluetoothManager == null) {
            m2.e("MicroMsg.BeaconManager", "bluetoothManager is null!", null);
            return;
        }
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        this.f295835a = adapter;
        if (adapter == null) {
            m2.e("MicroMsg.BeaconManager", "bluetoothAdapter is null!", null);
        } else {
            e.f295845c = adapter.isEnabled();
        }
    }

    public boolean a() {
        boolean z16;
        m2.j("MicroMsg.BeaconManager", "BeaconWorker:%d stop", Integer.valueOf(hashCode()));
        synchronized (this) {
            z16 = this.f295839e;
        }
        if (!z16) {
            m2.j("MicroMsg.BeaconManager", "BeaconWorker:%d, already stop", Integer.valueOf(hashCode()));
            return false;
        }
        ((ConcurrentHashMap) this.f295836b).clear();
        this.f295835a.stopLeScan(this.f295842h);
        this.f295839e = false;
        return true;
    }
}
