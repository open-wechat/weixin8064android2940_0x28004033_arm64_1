package i41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266665n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f266666o;

    /* renamed from: p, reason: collision with root package name */
    public String f266667p = "LE";

    /* renamed from: q, reason: collision with root package name */
    public long f266668q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f266669r = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f266670s = true;

    public d(String str) {
        this.f266665n = str;
    }

    @Override // k41.c, h41.l
    public void i(BluetoothGatt bluetoothGatt, int i16, int i17) {
        Object[] objArr = new Object[3];
        objArr[0] = bluetoothGatt != null ? bluetoothGatt.toString() : "";
        objArr[1] = k41.h.a(i16);
        objArr[2] = i17 == 2 ? "CONNECTED" : "DISCONNECTED";
        m2.j("MicroMsg.Ble.ConnectAction", "[onConnectionStateChange]gatt:%s gattStatus:%s, newState:%s", objArr);
        this.f286112a.f258907e = bluetoothGatt;
        if (i17 != 2) {
            if (i17 == 0) {
                this.f286115d.post(new c(this, i16));
            }
        } else {
            if (bluetoothGatt == null) {
                m2.s("MicroMsg.Ble.ConnectAction", "[onConnectionStateChange] gatt is null", new Object[0]);
                return;
            }
            m2.j("MicroMsg.Ble.ConnectAction", "[onConnectionStateChange] discoverServicesDelayMills: " + this.f266668q, new Object[0]);
            this.f286115d.postDelayed(new b(this, bluetoothGatt, i16), this.f266668q);
        }
    }

    @Override // k41.c, h41.l
    public void j(BluetoothGatt bluetoothGatt, int i16) {
        String strA = k41.h.a(i16);
        m2.j("MicroMsg.Ble.ConnectAction", "[onServicesDiscovered] status:%s", strA);
        this.f286112a.f258907e = bluetoothGatt;
        if (i16 == 0) {
            p(k41.m.f286144e);
        } else {
            p(new k41.m(10008, "fail:not found service, " + ("status: " + strA), f51.c.f225914d, null));
        }
        m();
        h41.k kVar = this.f286112a;
        kVar.getClass();
        if (bluetoothGatt != null && i16 == 0) {
            String address = bluetoothGatt.getDevice().getAddress();
            k41.k kVar2 = kVar.f258910h;
            if (kVar2 == null) {
                m2.s(kVar.f258903a, "notifyConnectionStateChange, onBleConnectionStateChange is null", new Object[0]);
            } else {
                kVar2.a(address, true);
            }
        }
    }

    @Override // k41.c
    public void l() {
        BluetoothGatt bluetoothGattConnectGatt;
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        if (bluetoothAdapterD == null) {
            m2.e("MicroMsg.Ble.ConnectAction", "action:%s, bluetoothAdapter is null", this);
            p(k41.m.f286148i);
            m();
            return;
        }
        String str = this.f266665n;
        if (str == null || !BluetoothAdapter.checkBluetoothAddress(str)) {
            m2.s("MicroMsg.Ble.ConnectAction", "action:%s, unspecified deviceId", this);
            p(k41.m.f286160u);
            m();
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.Ble.ConnectAction", "bluetooth is not enable.", new Object[0]);
            p(k41.m.f286148i);
            m();
            return;
        }
        if (this.f286112a.f258907e != null) {
            m2.s("MicroMsg.Ble.ConnectAction", "already connect, please close", new Object[0]);
            p(k41.m.f286159t);
            m();
            return;
        }
        BluetoothDevice remoteDevice = bluetoothAdapterD.getRemoteDevice(this.f266665n);
        if (remoteDevice == null) {
            m2.e("MicroMsg.Ble.ConnectAction", "Device not found, deviceId=%s", this.f266665n);
            p(k41.m.f286146g);
            m();
            return;
        }
        m2.j("MicroMsg.Ble.ConnectAction", "autoConnect:%b transport:%s", Boolean.valueOf(this.f266666o), this.f266667p);
        String upperCase = this.f266667p.toUpperCase();
        upperCase.getClass();
        switch (upperCase) {
            case "LE":
                bluetoothGattConnectGatt = remoteDevice.connectGatt(this.f286112a.f258904b, this.f266666o, new h41.a(this.f286112a), 2);
                break;
            case "AUTO":
                bluetoothGattConnectGatt = remoteDevice.connectGatt(this.f286112a.f258904b, this.f266666o, new h41.a(this.f286112a), 0);
                break;
            case "BREDR":
                bluetoothGattConnectGatt = remoteDevice.connectGatt(this.f286112a.f258904b, this.f266666o, new h41.a(this.f286112a), 1);
                break;
            default:
                bluetoothGattConnectGatt = remoteDevice.connectGatt(this.f286112a.f258904b, this.f266666o, new h41.a(this.f286112a), 2);
                break;
        }
        if (bluetoothGattConnectGatt != null) {
            m2.j("MicroMsg.Ble.ConnectAction", "mBluetoothGatt:%s", bluetoothGattConnectGatt);
            Object[] objArr = new Object[2];
            objArr[0] = this.f266665n;
            objArr[1] = Boolean.valueOf(Thread.currentThread() == Looper.getMainLooper().getThread());
            m2.j("MicroMsg.Ble.ConnectAction", "create a new connection deviceId=%s mainthread:%b", objArr);
            this.f286112a.f258907e = bluetoothGattConnectGatt;
            return;
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = this.f266665n;
        objArr2[1] = Boolean.valueOf(Thread.currentThread() == Looper.getMainLooper().getThread());
        m2.e("MicroMsg.Ble.ConnectAction", "Get Gatt fail!, deviceId=%s mainthread:%b", objArr2);
        p(k41.m.a("gatt is null"));
        m();
    }

    @Override // k41.c
    public String n() {
        return "ConnectAction";
    }

    @Override // k41.c
    public void o(k41.m mVar) {
        if (mVar.f286164a != 10012) {
            return;
        }
        this.f286112a.k(false);
    }

    @Override // k41.c
    public String toString() {
        return "ConnectAction#" + this.f286124m + "{deviceId='" + this.f266665n + "', debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
