package aj1;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f3911d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f3912e;

    /* renamed from: h, reason: collision with root package name */
    public n f3915h;

    /* renamed from: i, reason: collision with root package name */
    public m0 f3916i;

    /* renamed from: a, reason: collision with root package name */
    public h f3908a = null;

    /* renamed from: b, reason: collision with root package name */
    public Context f3909b = null;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3910c = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f3913f = false;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f3914g = false;

    /* renamed from: j, reason: collision with root package name */
    public final HashSet f3917j = new HashSet();

    /* renamed from: k, reason: collision with root package name */
    public final m f3918k = new d(this);

    /* renamed from: l, reason: collision with root package name */
    public final l0 f3919l = new g(this);

    public j(String str) {
        this.f3911d = null;
        this.f3912e = null;
        this.f3912e = new b(this);
        this.f3911d = new q3(str);
    }

    public static void a(j jVar, BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        HashSet hashSet = jVar.f3917j;
        if (!hashSet.isEmpty()) {
            long jH = ew1.i.h(bluetoothDevice.getAddress());
            if (hashSet.contains(Long.valueOf(jH))) {
                m2.j("MicroMsg.exdevice.BluetoothLEManager", "------onConnectPreScanFound------ sessionid = %d", Long.valueOf(jH));
                t tVar = (t) jVar.f3910c.get(String.valueOf(jH));
                if (tVar == null) {
                    m2.e("MicroMsg.exdevice.BluetoothLEManager", "null == les", null);
                    h hVar = jVar.f3908a;
                    if (hVar != null) {
                        hVar.a(jH, false);
                    }
                } else if (!tVar.b()) {
                    m2.e("MicroMsg.exdevice.BluetoothLEManager", "les.connect() Failed!!!", null);
                    h hVar2 = jVar.f3908a;
                    if (hVar2 != null) {
                        hVar2.a(jH, false);
                    }
                }
                hashSet.remove(Long.valueOf(jH));
                if (hashSet.isEmpty()) {
                    m2.j("MicroMsg.exdevice.BluetoothLEManager", "Connect PreScan is done.", null);
                }
            }
        }
        h hVar3 = jVar.f3908a;
        if (hVar3 != null) {
            nh5.a.g(null, dj1.n.a(((dj1.e) hVar3).f211890a, 3, 0, 0, new dj1.l(bluetoothDevice.getAddress(), bluetoothDevice.getName(), i16, bArr)));
        }
    }

    public final boolean b(boolean z16) {
        m0 m0Var;
        if (!eo.h.c(21) || (m0Var = this.f3916i) == null) {
            n nVar = this.f3915h;
            if (nVar != null) {
                return nVar.b(z16, this.f3918k);
            }
            m2.e("MicroMsg.exdevice.BluetoothLEManager", "Scanner is null", null);
            return false;
        }
        l0 l0Var = this.f3919l;
        m0Var.getClass();
        m2.j("MicroMsg.exdevice.NewBluetoothLEScanner", "(API21)execute scan", null);
        Boolean bool = (Boolean) new i0(m0Var, z16, l0Var).a(m0Var.f3939f);
        nh5.a.g(null, bool != null);
        return bool.booleanValue();
    }

    public boolean c() {
        nh5.a.g(null, this.f3914g);
        return this.f3909b.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public boolean d(boolean z16, int... iArr) {
        m2.j("MicroMsg.exdevice.BluetoothLEManager", "------scanLEDevice------".concat(z16 ? "true" : "false"), null);
        nh5.a.g(null, this.f3914g);
        if (!c()) {
            m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport", null);
            return false;
        }
        if (!ej1.a.a() && Build.VERSION.SDK_INT >= 31) {
            m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE connect and scan permission is disabled", null);
            return false;
        }
        if (!z16) {
            if (this.f3913f) {
                this.f3911d.removeCallbacks(this.f3912e);
                this.f3913f = false;
                b(false);
                e();
                h hVar = this.f3908a;
                if (hVar != null) {
                    m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BLE onDiscoverFinished***", null);
                    dj1.n nVar = ((dj1.e) hVar).f211890a;
                    nVar.f211908e.clear();
                    nh5.a.g(null, dj1.n.a(nVar, 2, 0, 0, null));
                }
            }
            return true;
        }
        if (this.f3913f) {
            return true;
        }
        if (b(z16)) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 1) {
                this.f3911d.postDelayed(this.f3912e, 10000L);
            } else {
                this.f3911d.removeCallbacks(this.f3912e);
            }
            this.f3913f = true;
            return true;
        }
        m2.e("MicroMsg.exdevice.BluetoothLEManager", "mAdapter.startLeScan Failed!!!", null);
        if (!this.f3917j.isEmpty()) {
            Iterator it = this.f3917j.iterator();
            while (it.hasNext()) {
                Long l16 = (Long) it.next();
                m2.e("MicroMsg.exdevice.BluetoothLEManager", "Cannot scan out Remote device(Mac = %d), Connect Failed!!!", l16);
                h hVar2 = this.f3908a;
                if (hVar2 != null) {
                    hVar2.a(l16.longValue(), false);
                }
            }
            this.f3917j.clear();
        }
        return false;
    }

    public final void e() {
        m2.j("MicroMsg.exdevice.BluetoothLEManager", "tryToCleanPreScanSet", null);
        HashSet hashSet = this.f3917j;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l16 = (Long) it.next();
            m2.e("MicroMsg.exdevice.BluetoothLEManager", "Cannot scan out Remote device(Mac = %d), Connect Failed!!!", l16);
            h hVar = this.f3908a;
            if (hVar != null) {
                hVar.a(l16.longValue(), false);
            }
        }
        hashSet.clear();
    }
}
