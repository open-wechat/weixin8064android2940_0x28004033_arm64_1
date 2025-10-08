package i41;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class l extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final Integer f266692n;

    /* renamed from: o, reason: collision with root package name */
    public final String f266693o;

    public l(Integer num, String str) {
        this.f266692n = num;
        this.f266693o = str;
    }

    @Override // k41.c, h41.l
    public void a(BluetoothGatt gatt, int i16, int i17) {
        o.g(gatt, "gatt");
        String strA = k41.h.a(i17);
        m2.j("MicroMsg.Ble.Action", "onMtuChanged: mtu = %d, status = %s", Integer.valueOf(i16), strA);
        if (i17 == 0) {
            Integer num = this.f266692n;
            if (num != null && i16 == num.intValue()) {
                p(new k41.m(0, "", f51.f.f225946a, Integer.valueOf(i16)));
            } else {
                p(new k41.m(-1, "fail:internal error", f51.c.f225914d, Integer.valueOf(i16)));
            }
        } else {
            p(k41.m.a("status: " + strA));
        }
        m();
    }

    @Override // k41.c
    public void l() {
        if (m41.b.d() == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, bluetoothAdapter is null", this);
            p(k41.m.f286148i);
            m();
            return;
        }
        String str = this.f266693o;
        if (str == null || !BluetoothAdapter.checkBluetoothAddress(str) || this.f266692n == null) {
            m2.s("MicroMsg.Ble.Action", "action:%s, unspecified deviceId", this);
            p(k41.m.f286160u);
            m();
            return;
        }
        if (!m41.b.b()) {
            m2.e("MicroMsg.Ble.Action", "bluetooth is not enable.", new Object[0]);
            p(k41.m.f286148i);
            m();
            return;
        }
        BluetoothGatt bluetoothGatt = this.f286112a.f258907e;
        if (bluetoothGatt == null) {
            p(k41.m.f286151l);
            m();
            return;
        }
        int iIntValue = this.f266692n.intValue();
        f51.d dVar = f51.f.f225952g;
        if (iIntValue > 512) {
            p(new k41.m(10013, "fail:invalid data, DEFAULT_MAX_MTU = 512", dVar, null));
            m();
            return;
        }
        if (this.f266692n.intValue() < 23) {
            p(new k41.m(10013, "fail:invalid data, DEFAULT_MIN_MTU = 23", dVar, null));
            m();
            return;
        }
        int i16 = this.f286112a.f258914l;
        m2.j("MicroMsg.Ble.Action", "action:" + this + ", mtuSize: " + this.f266692n + ", curMtu: " + i16, new Object[0]);
        Integer num = this.f266692n;
        if (num != null && num.intValue() == i16) {
            p(new k41.m(0, "", f51.f.f225946a, Integer.valueOf(i16)));
            m();
        } else {
            if (bluetoothGatt.requestMtu(this.f266692n.intValue())) {
                return;
            }
            p(k41.m.b("requestMtu fail"));
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "SetMtuAction";
    }
}
