package i41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes8.dex */
public class h extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266676n;

    /* renamed from: o, reason: collision with root package name */
    public final String f266677o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f266678p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f266679q;

    public h(String str, String str2, Integer num, boolean z16) {
        this.f266676n = str;
        this.f266677o = str2;
        this.f266678p = num;
        this.f266679q = z16;
    }

    @Override // k41.c, h41.l
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
        m2.j("MicroMsg.Ble.Action", "action:%s onDescriptorWrite status:%s", this, k41.h.a(i16));
        m();
    }

    @Override // k41.c
    public void l() {
        BluetoothGattCharacteristic characteristic;
        BluetoothGatt bluetoothGatt = this.f286112a.f258907e;
        if (bluetoothGatt == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, bluetoothGatt is null", this);
            p(k41.m.f286151l);
            m();
            return;
        }
        if (!m41.b.f(this.f266676n)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, serviceId is illegal", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(this.f266676n));
        if (service == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattService is null", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        if (!m41.b.f(this.f266677o)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, characteristicId is illegal", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        UUID uuidFromString = UUID.fromString(this.f266677o);
        Integer num = this.f266678p;
        if (num != null) {
            m2.j("MicroMsg.Ble.Action", "action:%s, handle: %d", this, num);
            Iterator<BluetoothGattCharacteristic> it = service.getCharacteristics().iterator();
            while (true) {
                if (!it.hasNext()) {
                    characteristic = null;
                    break;
                }
                characteristic = it.next();
                if (uuidFromString.equals(characteristic.getUuid()) && this.f266678p.intValue() == characteristic.getInstanceId()) {
                    break;
                }
            }
        } else {
            characteristic = service.getCharacteristic(uuidFromString);
        }
        if (characteristic == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattCharacteristic is null", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        if (!((characteristic.getProperties() & 16) > 0)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, not support notify", this);
            p(k41.m.f286152m);
            m();
            return;
        }
        if (!bluetoothGatt.setCharacteristicNotification(characteristic, this.f266679q)) {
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
        if (!descriptor.setValue(this.f266679q ? BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE : BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE)) {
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
        return "NotifyCharacteristicAction";
    }

    @Override // k41.c
    public String toString() {
        return "NotifyCharacteristicAction#" + this.f286124m + "{serviceId='" + this.f266676n + "', characteristicId='" + this.f266677o + "', enable=" + this.f266679q + ", debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
