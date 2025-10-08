package i41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266671n;

    public e(String deviceId) {
        o.g(deviceId, "deviceId");
        this.f266671n = deviceId;
    }

    @Override // k41.c, h41.l
    public void j(BluetoothGatt bluetoothGatt, int i16) {
        String strA = k41.h.a(i16);
        m2.j("MicroMsg.Ble.Action", "[onServicesDiscovered] status:%s", strA);
        if (i16 == 0) {
            p(k41.m.f286144e);
        } else {
            p(new k41.m(10008, "fail:not found service, " + ("status: " + strA), f51.c.f225914d, null));
        }
        m();
    }

    @Override // k41.c
    public void l() {
        if (m41.b.d() == null) {
            m2.s("MicroMsg.Ble.Action", "action:%s, bluetoothAdapter is null", this);
            p(k41.m.f286148i);
            m();
            return;
        }
        if (!m41.b.b()) {
            m2.s("MicroMsg.Ble.Action", "action:%s, bluetooth is not enable", this);
            p(k41.m.f286148i);
            m();
            return;
        }
        if (!BluetoothAdapter.checkBluetoothAddress(this.f266671n)) {
            m2.s("MicroMsg.Ble.Action", "action:%s, unspecified deviceId", this);
            p(k41.m.f286160u);
            m();
            return;
        }
        BluetoothGatt bluetoothGatt = this.f286112a.f258907e;
        if (bluetoothGatt == null) {
            m2.s("MicroMsg.Ble.Action", "action:%s, gattService is null", this);
            p(k41.m.f286151l);
            m();
        } else {
            if (bluetoothGatt.discoverServices()) {
                return;
            }
            m2.s("MicroMsg.Ble.Action", "action:%s, discoverServices fail", this);
            p(k41.m.b("discoverServices fail"));
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "DiscoverServicesAction";
    }
}
