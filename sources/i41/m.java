package i41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes8.dex */
public class m extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266694n;

    /* renamed from: o, reason: collision with root package name */
    public final String f266695o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f266696p;

    /* renamed from: q, reason: collision with root package name */
    public final int f266697q;

    /* renamed from: r, reason: collision with root package name */
    public final String f266698r;

    public m(String str, String str2, Integer num, int i16, String str3) {
        this.f266694n = str;
        this.f266695o = str2;
        this.f266696p = num;
        this.f266697q = i16;
        this.f266698r = str3;
    }

    @Override // k41.c, h41.l
    public void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
        String strA = k41.h.a(i16);
        m2.j("MicroMsg.Ble.Action", "action:%s onCharacteristicWrite status:%s", this, strA);
        if (i16 == 0) {
            p(k41.m.f286144e);
        } else {
            p(k41.m.b("status: " + strA));
        }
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
        if (!m41.b.f(this.f266694n)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, serviceId is illegal", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        BluetoothGattService service = bluetoothGatt.getService(UUID.fromString(this.f266694n));
        if (service == null) {
            m2.e("MicroMsg.Ble.Action", "action:%s, gattService is null", this);
            p(k41.m.f286149j);
            m();
            return;
        }
        if (!m41.b.f(this.f266695o)) {
            m2.e("MicroMsg.Ble.Action", "action:%s, characteristicId is illegal", this);
            p(k41.m.f286150k);
            m();
            return;
        }
        UUID uuidFromString = UUID.fromString(this.f266695o);
        Integer num = this.f266696p;
        if (num != null) {
            m2.j("MicroMsg.Ble.Action", "action:%s, handle: %d", this, num);
            Iterator<BluetoothGattCharacteristic> it = service.getCharacteristics().iterator();
            while (true) {
                if (!it.hasNext()) {
                    characteristic = null;
                    break;
                }
                characteristic = it.next();
                if (uuidFromString.equals(characteristic.getUuid()) && this.f266696p.intValue() == characteristic.getInstanceId()) {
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
        boolean z16 = (characteristic.getProperties() & 8) > 0;
        boolean z17 = (characteristic.getProperties() & 4) > 0;
        m2.e("MicroMsg.Ble.Action", "action:%s, writeType: %d, supportWrite: %b, supportWriteNoResponse: %b", this, Integer.valueOf(this.f266697q), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (!z16 && !z17) {
            p(k41.m.f286152m);
            m();
            return;
        }
        int i16 = this.f266697q;
        if ((1 == i16 && !z16) || (2 == i16 && !z17)) {
            p(k41.m.f286163x);
            m();
            return;
        }
        int writeType = characteristic.getWriteType();
        int i17 = this.f266697q;
        if (i17 == 1) {
            characteristic.setWriteType(2);
        } else if (i17 == 2) {
            characteristic.setWriteType(1);
        }
        byte[] bArrA = m41.b.a(Base64.decode(this.f266698r, 2));
        characteristic.setValue(bArrA);
        m2.s("MicroMsg.Ble.Action", "dataToWrite's length:%d", Integer.valueOf(bArrA.length));
        if (this.f286117f) {
            m2.j("MicroMsg.Ble.Action", "dataToWrite:%s", Arrays.toString(bArrA));
        }
        if (bluetoothGatt.writeCharacteristic(characteristic)) {
            characteristic.setWriteType(writeType);
            return;
        }
        m2.e("MicroMsg.Ble.Action", "action:%s bluetoothGatt.writeCharacteristic fail", this);
        characteristic.setWriteType(writeType);
        p(k41.m.b("writeCharacteristic fail"));
        m();
    }

    @Override // k41.c
    public String n() {
        return "WriteCharacteristicAction";
    }

    @Override // k41.c
    public String toString() {
        return "WriteCharacteristicAction#" + this.f286124m + "{serviceId='" + this.f266694n + "', characteristicId='" + this.f266695o + "', value='" + this.f266698r + "', debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
