package i41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;

/* loaded from: classes8.dex */
public class g extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266673n;

    /* renamed from: o, reason: collision with root package name */
    public final String f266674o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f266675p;

    public g(String str, String str2, boolean z16) {
        this.f266673n = str;
        this.f266674o = str2;
        this.f266675p = z16;
    }

    @Override // k41.c, h41.l
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        m2.j("MicroMsg.Ble.Action", "action:%s onDescriptorWrite status:%s", this, k41.h.a(i16));
        m();
    }

    @Override // k41.c
    public void l() {
        BluetoothGatt bluetoothGatt = this.f286112a.f258907e;
        if (bluetoothGatt == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, bluetoothGatt is null", this);
            p(k41.m.f286151l);
            m();
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(this.f266673n));
        if (service == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattService is null", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        if (!m41.b.f(this.f266674o)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, characteristicId is illegal", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(UUID.fromString(this.f266674o));
        if (characteristic == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattCharacteristic is null", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        if (!((characteristic.getProperties() & 32) > 0)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, not support indicate", this);
            p(k41.m.f286152m);
            m();
            return;
        }
        if (!bluetoothGatt.setCharacteristicNotification(characteristic, this.f266675p)) {
            m2.e("MicroMsg.Ble.Action", "action:%s bluetoothGatt.setCharacteristicNotification fail", this);
            p(k41.m.b("setCharacteristicNotification fail"));
            m();
            return;
        }
        BluetoothGattDescriptor descriptor = characteristic.getDescriptor(j41.a.f276601a);
        if (descriptor == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s gattCharacteristic.getDescriptor fail", this);
            p(k41.m.f286155p);
            m();
            return;
        }
        if (!descriptor.setValue(this.f266675p ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE)) {
            m2.e("MicroMsg.Ble.Action", "action:%s gattDescriptor.setValue fail", this);
            p(k41.m.f286156q);
            m();
        } else {
            if (bluetoothGatt.writeDescriptor(descriptor)) {
                p(k41.m.f286144e);
                return;
            }
            m2.e("MicroMsg.Ble.Action", "action:%s bluetoothGatt.writeDescriptor fail", this);
            p(k41.m.f286157r);
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "IndicateCharacteristicAction";
    }

    @Override // k41.c
    public String toString() {
        return "IndicateCharacteristicAction#" + this.f286124m + "{serviceId='" + this.f266673n + "', characteristicId='" + this.f266674o + "', enable=" + this.f266675p + ", debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
