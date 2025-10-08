package i41;

import android.bluetooth.BluetoothGatt;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266672n = "MicroMsg.Ble.Action#" + hashCode();

    @Override // k41.c, h41.l
    public void h(BluetoothGatt bluetoothGatt, int i16, int i17) {
        String strA = k41.h.a(i17);
        m2.j(this.f266672n, "onReadRemoteRssi, rssi: %d, statusDesc: %s", Integer.valueOf(i16), strA);
        if (i17 != 0) {
            p(k41.m.a("status: " + strA));
            m();
            return;
        }
        if (o.b(this.f286112a.f258907e, bluetoothGatt)) {
            p(new k41.m(0, "", f51.f.f225946a, Integer.valueOf(i16)));
            m();
        } else {
            m2.s(this.f266672n, "bluetoothGatt is not match", new Object[0]);
            p(new k41.m(-1, "fail:internal error", f51.f.f225949d, null));
            m();
        }
    }

    @Override // k41.c
    public void l() {
        if (!m41.b.b()) {
            m2.s(this.f266672n, "Bluetooth is not enable.", new Object[0]);
            p(k41.m.f286148i);
            m();
            return;
        }
        BluetoothGatt bluetoothGatt = this.f286112a.f258907e;
        if (bluetoothGatt == null) {
            m2.s(this.f266672n, "bluetoothGatt is null", new Object[0]);
            p(k41.m.f286151l);
            m();
        } else {
            if (bluetoothGatt.readRemoteRssi()) {
                return;
            }
            p(k41.m.b("readRemoteRssi fail"));
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "GetBLEDeviceRSSIAction";
    }
}
