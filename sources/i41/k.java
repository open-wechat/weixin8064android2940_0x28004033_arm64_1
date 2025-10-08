package i41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes8.dex */
public class k extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266689n;

    /* renamed from: o, reason: collision with root package name */
    public final String f266690o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f266691p;

    public k(String str, String str2, Integer num) {
        this.f266689n = str;
        this.f266690o = str2;
        this.f266691p = num;
    }

    @Override // k41.c, h41.l
    public void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        m2.j("MicroMsg.Ble.Action", "action:%s onCharacteristicRead status:%s", this, k41.h.a(i16));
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
        if (!m41.b.f(this.f266689n)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, serviceId is illegal", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(this.f266689n));
        if (service == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattService is null", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        if (!m41.b.f(this.f266690o)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, characteristicId is illegal", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        UUID uuidFromString = UUID.fromString(this.f266690o);
        Integer num = this.f266691p;
        if (num != null) {
            m2.j("MicroMsg.Ble.Action", "action:%s, handle: %d", this, num);
            Iterator<BluetoothGattCharacteristic> it = service.getCharacteristics().iterator();
            while (true) {
                if (!it.hasNext()) {
                    characteristic = null;
                    break;
                }
                characteristic = it.next();
                if (uuidFromString.equals(characteristic.getUuid()) && this.f266691p.intValue() == characteristic.getInstanceId()) {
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
        if (!((characteristic.getProperties() & 2) > 0)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, not support read", this);
            p(k41.m.f286152m);
            m();
        } else {
            if (bluetoothGatt.readCharacteristic(characteristic)) {
                p(k41.m.f286144e);
                return;
            }
            m2.e("MicroMsg.Ble.Action", "action:%s bluetoothGatt.readCharacteristic fail", this);
            p(k41.m.b("readCharacteristic fail"));
            m();
        }
    }

    @Override // k41.c
    public String n() {
        return "ReadCharacteristicAction";
    }

    @Override // k41.c
    public String toString() {
        return "ReadCharacteristicAction#" + this.f286124m + "{serviceId='" + this.f266689n + "', characteristicId='" + this.f266690o + "', debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
